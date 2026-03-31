package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse

interface FunnyJokeRepository {
    suspend fun getRandomJokeFromNetwork(): Either<ErrorResponse, Pair<FunnyJokeUI, String>>
    suspend fun saveJokeToStorage(joke: FunnyJokeUI, imageUrl: String)
    suspend fun getRandomSavedJoke(): Either<ErrorResponse, Pair<FunnyJokeUI, String>>
}