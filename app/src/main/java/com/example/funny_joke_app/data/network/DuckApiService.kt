package com.example.funny_joke_app.data.network

import com.squareup.moshi.JsonClass
import retrofit2.http.GET
import retrofit2.http.Query

interface DuckApiService {

    @GET("api/random")
    suspend fun getRandomDuckImage(): DuckApiResponse

    @GET("api/randomimg")
    suspend fun getRandomDuckImageUrl(): DuckApiResponse

    companion object {
        const val BASE_URL = "https://random-d.uk/"
    }
}

@JsonClass(generateAdapter = true)
data class DuckApiResponse(
    val url: String? = null,
    val message: String? = null
)