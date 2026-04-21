package com.example.transcriptiveai

data class TrainDataResponse(
    val dataset_id: String,
    val rows: Int,
    val run_id: String,
    val status: String,
    val model: String
)

data class TrainRunResponse(
    val run_id: String,
    val model: String,
    val status: String,
    val created_at: String? = null,
    val updated_at: String? = null,
    val dataset_id: String? = null,
    val outdir: String? = null,
    val metrics: Any? = null,
    val error: String? = null
)

data class NoteCreateRequest(
    val text: String,
    val model: String
)

data class NoteCreateResponse(
    val note_id: String,
    val status: String
)

data class NoteStatusResponse(
    val note_id: String,
    val status: String,
    val created_at: String? = null,
    val updated_at: String? = null,
    val error: String? = null
)

data class SoapFields(
    val subjective: String? = null,
    val objective: String? = null,
    val assessment: String? = null,
    val medications: String? = null,
    val plan: String? = null
)

data class TechnicalDetails(
    val raw_confidence: Double? = null,
    val margin: Double? = null,
    val model_dir_used: String? = null
)

data class NoteResultsResponse(
    val model_used: String? = null,
    val prediction: String? = null,
    val confidence: Double? = null,
    val confidence_band: String? = null,
    val patient_overview: String? = null,
    val soap: SoapFields? = null,
    val soap_summary: String? = null,
    val technical_details: TechnicalDetails? = null
)