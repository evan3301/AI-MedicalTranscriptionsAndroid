package com.example.transcriptiveai.network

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
    val created_at: String?,
    val updated_at: String?,
    val dataset_id: String?,
    val outdir: String?,
    val metrics: Any?,   // server returns nested object; we will pretty-print JSON
    val error: String?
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
    val created_at: String?,
    val updated_at: String?,
    val error: String?
)

// /notes/{id}/results returns a dictionary-like JSON with our keys
data class NoteResultsResponse(
    val model_used: String?,
    val prediction: String?,
    val confidence: Double?,
    val soap_summary: String?
)