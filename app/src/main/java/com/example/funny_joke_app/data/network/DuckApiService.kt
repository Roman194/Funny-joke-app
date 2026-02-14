package com.example.funny_joke_app.data.network

import retrofit2.http.GET

interface DuckApiService {
    @GET("random")
    suspend fun getRandomDuckImage(): DuckImageResponse
}

data class DuckImageResponse(
    val url: String
)

