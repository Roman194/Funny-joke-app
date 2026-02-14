package com.example.funny_joke_app.data.network

import retrofit2.http.GET

interface DuckApiService {
    @GET("random")
    suspend fun getRandomDuck(): retrofit2.Response<String>
}