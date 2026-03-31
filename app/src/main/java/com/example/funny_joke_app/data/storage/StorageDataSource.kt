package com.example.funny_joke_app.data.storage

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

class StorageDataSource @Inject constructor(
    private val jokeDao: FunnyJokeDao
) {
    suspend fun saveJoke(joke: FunnyJokeEntity) {
        jokeDao.saveJoke(joke)
    }

    suspend fun getRandomSavedJoke(): Either<ErrorResponse, Pair<FunnyJokeEntity, String>> {
        val result = jokeDao.getRandomSavedJoke()
        
        if (result.isFail()) {
            return result.map { it as ErrorResponse }
        }
        
        val jokeEntity = result as Either.Success<FunnyJokeEntity>
        // Convert HTTP to HTTPS for duck image URL
        val secureDuckUrl = jokeEntity.value.imageUrl.replace("^http://".toRegex(), "https://")
        
        return Either.success(Pair(jokeEntity.value, secureDuckUrl))
    }
}