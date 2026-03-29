package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.DuckImageResponse
import com.example.funny_joke_app.models.data.ErrorResponse
import retrofit2.http.GET

interface DuckApiService {
    @GET("api/random")
    suspend fun getRandomDuck(): Either<ErrorResponse, DuckImageResponse>
}
