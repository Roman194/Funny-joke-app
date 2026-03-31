package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.BuildConfig.HUMOR_API_KEY
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.QueryMap

interface HumorApiService {
    @GET("jokes/random")
    @Headers("Authorization: Bearer $HUMOR_API_KEY")
    suspend fun getRandomJoke(@QueryMap params: Map<String, Any>): Either<ErrorResponse, FunnyJokeDTO>
}