package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.DuckImageResponse
import com.example.funny_joke_app.models.data.ErrorResponse
import retrofit2.Call
import retrofit2.http.GET

/**
 * Retrofit service interface for Duck API
 * Base URL: https://random-d.uk/api/
 */
interface DuckApiService {

    @GET("random")
    fun getRandomDuckImage(): Call<Either<ErrorResponse, DuckImageResponse>>
}
