package com.example.funny_joke_app.data.network

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import javax.inject.Inject

class NetworkDataSource @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService
) {
    suspend fun fetchRandomJoke(): Either<ErrorResponse, Pair<FunnyJokeDTO, String>> {
        val jokeResult = humorApiService.getRandomJoke(mapOf("api-key" to BuildConfig.HUMOR_API_KEY))
        
        if (jokeResult.isFail()) {
            return jokeResult.map { it as ErrorResponse }
        }
        
        val duckResult = duckApiService.getRandomDuckImage()
        if (duckResult.isFail()) {
            return duckResult.map { it as ErrorResponse }
        }
        
        val joke = jokeResult as Either.Success<FunnyJokeDTO>
        val duckUrl = duckResult as Either.Success<String>
        
        // Convert HTTP to HTTPS for duck image URL
        val secureDuckUrl = duckUrl.value.replace("^http://".toRegex(), "https://")
        
        return Either.success(Pair(joke.value, secureDuckUrl))
    }
}