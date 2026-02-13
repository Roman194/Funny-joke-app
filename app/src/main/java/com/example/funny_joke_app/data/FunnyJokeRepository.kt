package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity

interface FunnyJokeRepository {

    suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO>

    suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity>

    suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity>
}