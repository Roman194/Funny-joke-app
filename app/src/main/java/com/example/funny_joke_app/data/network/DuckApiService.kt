package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.models.data.DuckImageResponse
import retrofit2.http.GET

interface DuckApiService {
    @GET("random")
    suspend fun getRandomDuckImage(): DuckImageResponse
}


