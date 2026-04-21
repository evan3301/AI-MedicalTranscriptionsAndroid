package com.example.transcriptiveai.feature.demo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.transcriptiveai.network.ApiClient
import com.example.transcriptiveai.network.NoteCreateRequest
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

class DemoViewModel(app: Application) : AndroidViewModel(app) {
    private val api = ApiClient.api

    var state: DemoUiState = DemoUiState()
        private set

    private fun setState(copy: DemoUiState) {
        state = copy
    }

    fun selectTier(tier: ModelTier) {
        setState(state.copy(selectedTier = tier))
    }

    fun runDemoUploadTrainAndDiagnose() {
        viewModelScope.launch {
            try {
                setState(
                    state.copy(
                        isRunning = true,
                        error = null,
                        statusLine = "Uploading train.csv..."
                    )
                )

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

                var finalTrainStatus: String? = null
                var finalMetricsPretty: String? = null

                repeat(60) {
                    val run = api.getTrainRun(uploadResp.run_id)
                    if (run.status == "complete" || run.status == "failed") {
                        finalTrainStatus = run.status
                        finalMetricsPretty = run.metrics?.toString()
                        return@repeat
                    }
                    delay(500)
                }

                setState(
                    state.copy(
                        trainFinalStatus = finalTrainStatus ?: "running",
                        trainMetricsPretty = finalMetricsPretty,
                        statusLine = "Running a sample diagnosis..."
                    )
                )

                val sampleText =
                    "Chief complaint: fever and cough for 3 days. Assessment: viral URI. Plan: rest and fluids. Medications: aspirin 81 mg."

                val note = api.createNote(
                    NoteCreateRequest(
                        text = sampleText,
                        model = model
                    )
                )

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
                            statusLine = "Diagnosis still running."
                        )
                    )
                    return@launch
                }

                val results = api.getNoteResults(note.note_id)
                val prediction = results["prediction"]?.toString()
                val confidence = results["confidence"]?.toString()?.toDoubleOrNull()
                val soap = results["soap_summary"]?.toString()

                setState(
                    state.copy(
                        isRunning = false,
                        statusLine = "Done.",
                        notePrediction = prediction,
                        noteConfidence = confidence?.let { "${(it * 100.0).toInt()}%" },
                        noteSoap = soap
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
}