package com.example.transcriptiveai

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

enum class ModelTier(val display: String, val serverModel: String) {
    INSTANT("Instant", "nb"),
    STANDARD("Standard", "logreg"),
    THINKING("Thinking", "distilbert")
}

data class UiState(
    val selectedTier: ModelTier = ModelTier.INSTANT,
    val isRunning: Boolean = false,
    val statusLine: String = "",
    val trainRunId: String? = null,
    val trainFinalStatus: String? = null,
    val trainMetricsPretty: String? = null,
    val notePrediction: String? = null,
    val noteConfidence: String? = null,
    val noteSoap: String? = null,
    val error: String? = null
)

class DemoViewModel(app: Application) : AndroidViewModel(app) {
    private val api = ApiClient.api

    var state: UiState = UiState()
        private set

    private fun setState(copy: UiState) {
        state = copy
        // Compose will recompose if state is held by mutableStateOf in Activity; we’ll do that there.
    }

    fun selectTier(tier: ModelTier) {
        setState(state.copy(selectedTier = tier))
    }

    fun runDemoUploadTrainAndDiagnose() {
        viewModelScope.launch {
            try {
                setState(state.copy(isRunning = true, error = null, statusLine = "Uploading train.csv..."))

                // Load train.csv from assets
                val ctx = getApplication<Application>().applicationContext
                val csvBytes = ctx.assets.open("train.csv").use { it.readBytes() }

                val reqBody = csvBytes.toRequestBody("text/csv".toMediaType())
                val part = MultipartBody.Part.createFormData("file", "train.csv", reqBody)

                // 1) Upload + auto-train
                val model = state.selectedTier.serverModel
                val uploadResp = api.uploadTrainData(model = model, file = part)

                setState(state.copy(
                    statusLine = "Training started (run_id=${uploadResp.run_id}). Polling...",
                    trainRunId = uploadResp.run_id
                ))

                // Poll training (don’t obsess on timing; for demo we’ll wait up to ~30s)
                var finalTrain: TrainRunResponse? = null
                repeat(60) { // 60 * 500ms = 30s
                    val run = api.getTrainRun(uploadResp.run_id)
                    if (run.status == "complete" || run.status == "failed") {
                        finalTrain = run
                        return@repeat
                    }
                    delay(500)
                }

                val trainStatus = finalTrain?.status ?: "running"
                val metricsPretty = finalTrain?.metrics?.let { prettyJson(it) }

                setState(state.copy(
                    trainFinalStatus = trainStatus,
                    trainMetricsPretty = metricsPretty,
                    statusLine = "Training status: $trainStatus. Running a sample diagnosis..."
                ))

                // 2) Run a sample diagnosis through the same tier
                val sampleText =
                    "Chief complaint: fever and cough for 3 days. Assessment: viral URI. Plan: rest and fluids. Medications: aspirin 81 mg."

                val note = api.createNote(NoteCreateRequest(text = sampleText, model = model))

                // Poll note until complete
                var done = false
                repeat(80) { // 80 * 250ms = 20s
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
                    setState(state.copy(
                        isRunning = false,
                        statusLine = "Diagnosis still running (async). You can poll in the server logs.",
                    ))
                    return@launch
                }

                val results = api.getNoteResults(note.note_id)
                val prediction = results["prediction"]?.toString()
                val confidence = results["confidence"]?.toString()?.toDoubleOrNull()
                val soap = results["soap_summary"]?.toString()

                setState(state.copy(
                    isRunning = false,
                    statusLine = "Done.",
                    notePrediction = prediction,
                    noteConfidence = confidence?.let { "${(it * 100.0).toInt()}%" },
                    noteSoap = soap
                ))

            } catch (e: Exception) {
                setState(state.copy(isRunning = false, error = e.message ?: e.toString(), statusLine = "Error."))
            }
        }
    }

    private fun prettyJson(any: Any): String {
        // Minimal pretty-print without extra libraries
        return any.toString()
            .replace("{", "{\n  ")
            .replace(", ", ",\n  ")
            .replace("}", "\n}")
    }
}