package com.example.funny_joke_app.data.network

import retrofit2.http.GET

interface DuckApiService {
    @GET("api/randomimg")
    suspend fun getRandomDuckImage(): String
}
