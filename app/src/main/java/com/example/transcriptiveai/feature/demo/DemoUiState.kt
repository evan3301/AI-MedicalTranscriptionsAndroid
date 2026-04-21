package com.example.transcriptiveai.feature.demo

enum class ModelTier(val display: String, val serverModel: String) {
    INSTANT("Instant", "nb"),
    STANDARD("Standard", "logreg"),
    THINKING("Thinking", "distilbert")
}

data class DemoUiState(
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