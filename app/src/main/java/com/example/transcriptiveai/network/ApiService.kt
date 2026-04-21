package com.example.transcriptiveai.network

import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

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
    suspend fun getNoteResults(@Path("noteId") noteId: String): Map<String, Any?> // safer than strict model
}