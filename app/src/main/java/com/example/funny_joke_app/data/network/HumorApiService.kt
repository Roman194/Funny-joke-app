package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.models.data.FunnyJokeDTO
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface HumorApiService {
    @Headers("Content-Type: application/json")
    @GET("jokes/random")
    suspend fun getRandomJoke(
        @Query("api-key") apiKey: String,
        @Query("type") type: String = "any"
    ): retrofit2.Response<FunnyJokeDTO>
}