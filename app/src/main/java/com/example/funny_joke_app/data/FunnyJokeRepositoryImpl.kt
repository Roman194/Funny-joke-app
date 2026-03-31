package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.NetworkDataSource
import com.example.funny_joke_app.data.storage.StorageDataSource
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

//Lingma 3rd prompt 1st attempt
class FunnyJokeRepositoryImpl @Inject constructor(
    private val networkDataSource: NetworkDataSource,
    private val storageDataSource: StorageDataSource
) {
    override suspend fun getRandomJokeFromNetwork(): Either<ErrorResponse, Pair<FunnyJokeUI, String>> {
        val result = networkDataSource.fetchRandomJoke()
        
        return when (result) {
            is Either.Left -> result // Already an error
            is Either.Right -> {
                val jokeUI = result.value.first.toUIModel()
                Either.Right(Pair(jokeUI, result.value.second))
            }
        }
    }

    override suspend fun saveJokeToStorage(joke: FunnyJokeUI, imageUrl: String) {
        val entity = FunnyJokeEntity(
            id = System.currentTimeMillis(),
            text = joke.text,
            category = joke.category ?: "Unknown",
            imageUrl = imageUrl
        )
        storageDataSource.saveJoke(entity)
    }

    override suspend fun getRandomSavedJoke(): Either<ErrorResponse, Pair<FunnyJokeUI, String>> {
        val result = storageDataSource.getRandomSavedJoke()
        
        return when (result) {
            is Either.Left -> result // Already an error
            is Either.Right -> {
                val jokeUI = result.value.first.toUIModel()
                Either.Right(Pair(jokeUI, result.value.second))
            }
        }
    }
    }
}