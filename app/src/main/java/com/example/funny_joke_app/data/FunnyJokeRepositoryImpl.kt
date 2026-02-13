package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.ErrorResponse
import com.example.funny_joke_app.models.FunnyJokeDTO
import com.example.funny_joke_app.models.FunnyJokeEntity

class FunnyJokeRepositoryImpl(): FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        TODO("Not yet implemented")
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        TODO("Not yet implemented")
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeRepository> {
        TODO("Not yet implemented")
    }

}