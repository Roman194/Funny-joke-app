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
        val jokeResult = humorApiService.getRandomJoke(mapOf("apiKey" to BuildConfig.HUMOR_API_KEY))
        
        if (jokeResult.isLeft()) {
            return jokeResult.map { it as ErrorResponse }
        }
        
        val duckResult = duckApiService.getRandomDuckImage()
        if (duckResult.isLeft()) {
            return duckResult.map { it as ErrorResponse }
        }
        
        val joke = jokeResult as Either.Right<FunnyJokeDTO>
        val duckUrl = duckResult as Either.Right<String>
        
        // Convert HTTP to HTTPS for duck image URL
        val secureDuckUrl = duckUrl.value.replace("^http://".toRegex(), "https://")
        
        return Either.Right(Pair(joke.value, secureDuckUrl))
    }
}