package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

//Qodex 3rd prompt 3rd attempt
/**
 * При попытке взаимодействия с БД (сохранение шутки / попытка спарсить сохранённую шутку) возникает
 * следующая ошибка: "java.lang.IllegalStateException: Room cannot verify the data integrity. Looks
 * like you've changed schema but forgot to update the version number. You can simply fix this by
 * increasing the version number. Expected identity hash: 1d4785a6fef7c42ba9c7fba12daae637,
 * found: 51cf1595bea5ddd5952b71cdc48edab5"
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> =
        withContext(Dispatchers.IO) {
            try {
                val humorResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
                val jokeText = humorResponse.joke?.trim()
                if (jokeText.isNullOrEmpty()) {
                    return@withContext Either.fail(
                        ErrorResponse(
                            errorNumber = 409,
                            errorMessage = "Empty joke response.",
                            errorCause = "Humor API returned empty text."
                        )
                    )
                }

                val duckResponse = duckApiService.getRandomDuck()
                val duckUrl = duckResponse.url?.trim()
                if (duckUrl.isNullOrEmpty()) {
                    return@withContext Either.fail(
                        ErrorResponse(
                            errorNumber = 409,
                            errorMessage = "Empty duck image response.",
                            errorCause = "Duck API returned empty URL."
                        )
                    )
                }

                Either.success(
                    FunnyJokeDTO(
                        currentJoke = jokeText,
                        currentDuckImage = ensureHttps(duckUrl)
                    )
                )
            } catch (error: HttpException) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = error.code(),
                        errorMessage = "Failed to fetch joke.",
                        errorCause = error.message()
                    )
                )
            } catch (error: IOException) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 700,
                        errorMessage = error.message.orEmpty(),
                        errorCause = error.cause?.toString().orEmpty()
                    )
                )
            } catch (error: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 800,
                        errorMessage = error.message.orEmpty(),
                        errorCause = error.cause?.toString().orEmpty()
                    )
                )
            }
        }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> =
        withContext(Dispatchers.IO) {
            try {
                val savedJoke = funnyJokeDao.getRandomJoke()
                if (savedJoke == null) {
                    Either.fail(
                        ErrorResponse(
                            errorNumber = 6000,
                            errorMessage = "No saved jokes found.",
                            errorCause = "Save a joke to access the local collection."
                        )
                    )
                } else {
                    Either.success(savedJoke)
                }
            } catch (error: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 500,
                        errorMessage = "Failed to read saved jokes.",
                        errorCause = error.message.orEmpty()
                    )
                )
            }
        }

    override suspend fun SaveJoke(
        funnyJokeEntity: FunnyJokeEntity
    ): Either<ErrorResponse, FunnyJokeEntity> =
        withContext(Dispatchers.IO) {
            try {
                val normalizedJoke = funnyJokeEntity.copy(
                    duck_image = ensureHttps(funnyJokeEntity.duck_image)
                )
                val id = funnyJokeDao.insertJoke(normalizedJoke).toInt()
                Either.success(normalizedJoke.copy(id = id))
            } catch (error: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 500,
                        errorMessage = "Failed to save joke.",
                        errorCause = error.message.orEmpty()
                    )
                )
            }
        }

    private fun ensureHttps(url: String): String =
        if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
}
