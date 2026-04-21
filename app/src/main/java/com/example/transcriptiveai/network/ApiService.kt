package com.example.transcriptiveai.network

import com.example.transcriptiveai.NoteCreateRequest
import com.example.transcriptiveai.NoteCreateResponse
import com.example.transcriptiveai.NoteResultsResponse
import com.example.transcriptiveai.NoteStatusResponse
import com.example.transcriptiveai.TrainDataResponse
import com.example.transcriptiveai.TrainRunResponse
import okhttp3.MultipartBody
import retrofit2.http.*

interface ApiService {
    @Multipart
    @POST("/train/data")
    suspend fun uploadTrainData(
        @Query("model") model: String,
        @Part file: MultipartBody.Part
    ): TrainDataResponse

    @GET("/train/runs/{runId}")
    suspend fun getTrainRun(@Path("runId") runId: String): TrainRunResponse

    @POST("/notes")
    suspend fun createNote(@Body body: NoteCreateRequest): NoteCreateResponse

    @GET("/notes/{noteId}")
    suspend fun getNoteStatus(@Path("noteId") noteId: String): NoteStatusResponse

    @GET("/notes/{noteId}/results")
    suspend fun getNoteResults(@Path("noteId") noteId: String): NoteResultsResponse
}