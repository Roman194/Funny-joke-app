package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.DuckApiResponse
import com.example.funny_joke_app.models.data.ErrorResponse
import retrofit2.Call
import retrofit2.http.GET

interface DuckApiService {
    @GET("random")
    fun getRandomDuck(): Call<Either<ErrorResponse, DuckApiResponse>>
}
