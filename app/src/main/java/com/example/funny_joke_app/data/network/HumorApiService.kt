package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.models.data.HumorJokeResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HumorApiService {
    @GET("jokes/random")
    suspend fun getRandomJoke(
        @Query("api-key") apiKey: String
    ): Response<HumorJokeResponse>
}
