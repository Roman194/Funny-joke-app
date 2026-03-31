package com.example.funny_joke_app.data


import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.NetworkDataSource
import com.example.funny_joke_app.data.storage.StorageDataSource
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

//Lingma 3rd prompt 2nd attempt
/**
 * Код не работает. Обрати внимание на Either. У меня используется кастомная реализация этого
 * подхода, поэтому надо использовать не Left/Right, а fail/success. Также обрати внимание на
 * авторизацию humor API. Ключ прикрепляется к URL как один из параметров (?api-key=) и никакой
 * Bearer там использоваться не должен. Также ты сделал новый ViewModel файл и при этом не удалил
 * старый. Удали старый и поставь на его место новый. Ещё в MainActivity по каким-то причинам IDE
 * перестала распознавать FunnyJokeAppTheme. Исправь это тоже пожалуйста
 */
class FunnyJokeRepositoryImpl @Inject constructor(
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