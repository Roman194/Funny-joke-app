package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.models.data.DuckApiResponse
import retrofit2.http.GET

interface DuckApiService {
    @GET("api/random")
    suspend fun getRandomDuckImage(): DuckApiResponse
}
