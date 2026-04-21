package com.example.transcriptiveai.feature.demo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.transcriptiveai.NoteCreateRequest
import com.example.transcriptiveai.TrainRunResponse
import com.example.transcriptiveai.network.ApiClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class UiState(
    val selectedTier: ModelTier = ModelTier.INSTANT,
    val isRunning: Boolean = false,
    val statusLine: String = "",
    val trainRunId: String? = null,
    val trainFinalStatus: String? = null,
    val trainMetricsPretty: String? = null,

    val notePrediction: String? = null,
    val noteConfidence: String? = null,
    val noteConfidenceBand: String? = null,

    val patientOverview: String? = null,

    val soapMedications: String? = null,
    val soapPlan: String? = null,

    val additionalSubjective: String? = null,
    val additionalObjective: String? = null,
    val additionalAssessment: String? = null,

    val technicalRawConfidence: String? = null,
    val technicalMargin: String? = null,

    val error: String? = null
)

class DemoViewModel(app: Application) : AndroidViewModel(app) {
    private val api = ApiClient.api

    var state: UiState = UiState()
        private set

    private fun setState(copy: UiState) {
        state = copy
    }

    fun selectTier(tier: ModelTier) {
        setState(state.copy(selectedTier = tier))
    }

    fun runDemoUploadTrainAndDiagnose() {
        viewModelScope.launch {
            try {
                setState(state.copy(isRunning = true, error = null, statusLine = "Uploading train.csv..."))

                val ctx = getApplication<Application>().applicationContext
                val csvBytes = ctx.assets.open("train.csv").use { it.readBytes() }

                val reqBody = csvBytes.toRequestBody("text/csv".toMediaType())
                val part = MultipartBody.Part.createFormData("file", "train.csv", reqBody)

                val model = state.selectedTier.serverModel
                val uploadResp = api.uploadTrainData(model = model, file = part)

                setState(
                    state.copy(
                        statusLine = "Training started (run_id=${uploadResp.run_id}). Polling...",
                        trainRunId = uploadResp.run_id
                    )
                )

                var finalTrain: TrainRunResponse? = null
                repeat(60) {
                    val run = api.getTrainRun(uploadResp.run_id)
                    if (run.status == "complete" || run.status == "failed") {
                        finalTrain = run
                        return@repeat
                    }
                    delay(500)
                }

                val trainStatus = finalTrain?.status ?: "running"
                val metricsPretty = finalTrain?.metrics?.let { prettyJson(it) }

                setState(
                    state.copy(
                        trainFinalStatus = trainStatus,
                        trainMetricsPretty = metricsPretty,
                        statusLine = "Training status: $trainStatus. Running a sample diagnosis..."
                    )
                )

                val sampleText =
                    "Chief complaint: fever and cough for 3 days. Assessment: viral URI. Plan: rest and fluids. Medications: aspirin 81 mg."

                val note = api.createNote(NoteCreateRequest(text = sampleText, model = model))

                var done = false
                repeat(80) {
                    val st = api.getNoteStatus(note.note_id)
                    if (st.status == "complete") {
                        done = true
                        return@repeat
                    }
                    if (st.status == "failed") {
                        throw IOException(st.error ?: "Note failed")
                    }
                    delay(250)
                }

                if (!done) {
                    setState(
                        state.copy(
                            isRunning = false,
                            statusLine = "Diagnosis still running (async). You can poll in the server logs."
                        )
                    )
                    return@launch
                }

                val results = api.getNoteResults(note.note_id)

                val confidencePct = results.confidence?.let { "${(it * 100.0).toInt()}%" }
                val rawConfidencePct = results.technical_details?.raw_confidence?.let { "${(it * 100.0).toInt()}%" }

                setState(
                    state.copy(
                        isRunning = false,
                        statusLine = "Done.",

                        notePrediction = results.prediction,
                        noteConfidence = confidencePct,
                        noteConfidenceBand = results.confidence_band,

                        patientOverview = results.patient_overview,

                        soapMedications = results.soap?.medications,
                        soapPlan = results.soap?.plan,

                        additionalSubjective = results.soap?.subjective,
                        additionalObjective = results.soap?.objective,
                        additionalAssessment = results.soap?.assessment,

                        technicalRawConfidence = rawConfidencePct,
                        technicalMargin = results.technical_details?.margin?.toString()
                    )
                )
            } catch (e: Exception) {
                setState(
                    state.copy(
                        isRunning = false,
                        error = e.message ?: e.toString(),
                        statusLine = "Error."
                    )
                )
            }
        }
    }

    private fun prettyJson(any: Any): String {
        return any.toString()
            .replace("{", "{\n  ")
            .replace(", ", ",\n  ")
            .replace("}", "\n}")
    }
}