package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.models.data.DuckRandomResponse
import retrofit2.http.GET

interface DuckApiService {
    @GET("random")
    suspend fun getRandomDuck(): DuckRandomResponse
}
