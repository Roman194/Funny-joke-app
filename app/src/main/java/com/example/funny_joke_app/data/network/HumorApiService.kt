package com.example.funny_joke_app.data.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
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

@JsonClass(generateAdapter = true)
data class HumorApiResponse(
    @Json(name = "id") val id: Int? = null,
    @Json(name = "joke") val joke: String? = null,
    @Json(name = "category") val category: String? = null,
    @Json(name = "lang") val lang: String? = null
)