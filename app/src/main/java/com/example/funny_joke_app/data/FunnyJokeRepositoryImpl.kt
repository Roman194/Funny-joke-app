package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity

class FunnyJokeRepositoryImpl(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        val jokeResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)

        return when (jokeResponse) {
            is Either.Fail -> Either.fail(jokeResponse.value)
            is Either.Success -> {
                val duckResponse = duckApiService.getRandomDuck()
                when (duckResponse) {
                    is Either.Fail -> Either.fail(duckResponse.value)
                    is Either.Success -> {
                        Either.success(
                            FunnyJokeDTO(
                                currentJoke = jokeResponse.value.joke,
                                currentDuckImage = transformHttpToHttps(duckResponse.value.url)
                            )
                        )
                    }
                }
            }
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        val joke = funnyJokeDao.getRandomJoke()
        return if (joke != null) {
            Either.success(joke)
        } else {
            Either.fail(
                ErrorResponse(
                    errorNumber = 6000,
                    errorMessage = "Сохраненные шутки отсутствуют. Пожалуйста, сохраните шутку сначала.",
                    errorCause = "Database is empty."
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            funnyJokeDao.insertJoke(funnyJokeEntity)
            Either.success(funnyJokeEntity)
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 123,
                    errorMessage = "Не удалось сохранить шутку. Пожалуйста, попробуйте еще раз.",
                    errorCause = e.message ?: "Unknown database error"
                )
            )
        }
    }

    private fun transformHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}