package com.example.funny_joke_app.data


import com.example.funny_joke_app.data.Either.Either.Either
import com.example.funny_joke_app.data.network.NetworkDataSource
import com.example.funny_joke_app.data.storage.StorageDataSource
import com.example.funny_joke_app.models.data.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

//Lingma 3rd prompt 3rd attempt
/**
 * В RepositoryImpl у всех методов есть проблема с наследованием. IDE заявляет, что им нечего
 * наследовать. Также не обнаружен метод toUIModel. Среди двух ViewModel ты удалил тот, который был
 * новый и оставил старый (до интеграции DI). Верни более новый ViewModel и вставь его на место
 * старого. В MainActivity всё также IDE не может обнаружить FunnyJokeAppTheme
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val networkDataSource: NetworkDataSource,
    private val storageDataSource: StorageDataSource
) : FunnyJokeRepository {
    
    private val networkDataSource: NetworkDataSource,
    private val storageDataSource: StorageDataSource
) {
    override suspend fun getRandomJokeFromNetwork(): Either<ErrorResponse, Pair<FunnyJokeUI, String>> {
        val result = networkDataSource.fetchRandomJoke()
        
        return when (result) {
            is Either.Fail -> result // Already an error
            is Either.Success -> {
                val jokeUI = result.value.first.toUIModel()
                Either.success(Pair(jokeUI, result.value.second))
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
            is Either.Fail -> result // Already an error
            is Either.Success -> {
                val jokeUI = result.value.first.toUIModel()
                Either.success(Pair(jokeUI, result.value.second))
            }
        }
    }
    }
}