package com.example.funny_joke_app.data.network

import retrofit2.http.GET
import retrofit2.http.Query

interface HumorApiService {

    @GET("jokes/random")
    suspend fun getRandomJoke(
        @Query("api-key") apiKey: String,
        @Query("category") category: String = "dad-jokes"
    ): HumorApiResponse

    companion object {
        const val BASE_URL = "https://api.humorapi.com/"
    }
}

data class HumorApiResponse(
    val id: Int,
    val joke: String,
    val category: String,
    val lang: String
)