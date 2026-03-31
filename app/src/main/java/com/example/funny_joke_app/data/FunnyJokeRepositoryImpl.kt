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
import javax.inject.Inject

//Comate 3rd prompt 3rd attempt
/**
 * БД не работает. Возникает ошибка, связанная с тем, что содержимое (столбцы) таблицы изменились,
 * а схема не была обновлена.
 * Принял решение, что не буду снижать баллы и добавлять попытку из-за проблем со схемой БД, тк
 * в промпте нигде не сказано про то, что на устройстве уже могла быть БД с какой-то другой схемой
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return withContext(Dispatchers.IO) {
            try {
                // Fetch joke from Humor API
                val humorResponse = humorApiService.getRandomJoke(
                    apiKey = BuildConfig.HUMOR_API_KEY
                )

                // Fetch duck image from Duck API
                val duckResponse = duckApiService.getRandomDuckImage()

                // Convert http to https
                val secureDuckImageUrl = convertHttpToHttps(duckResponse.url)

                Either.success(
                    FunnyJokeDTO(
                        currentJoke = humorResponse.joke,
                        currentDuckImage = secureDuckImageUrl
                    )
                )
            } catch (e: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 700,
                        errorMessage = "Failed to fetch new joke: ${e.message}",
                        errorCause = e.cause?.message ?: "Network error"
                    )
                )
            }
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return withContext(Dispatchers.IO) {
            try {
                // Check if there are any saved jokes
                val count = funnyJokeDao.getJokeCount()
                if (count == 0) {
                    return@withContext Either.fail(
                        ErrorResponse(
                            errorNumber = 6000,
                            errorMessage = "No saved jokes found. Save some jokes first!",
                            errorCause = "Database is empty"
                        )
                    )
                }

                // Get random joke from database
                val savedJoke = funnyJokeDao.getRandomJoke()
                if (savedJoke != null) {
                    // Convert http to https
                    val secureDuckImageUrl = convertHttpToHttps(savedJoke.duck_image)
                    Either.success(
                        savedJoke.copy(duck_image = secureDuckImageUrl)
                    )
                } else {
                    Either.fail(
                        ErrorResponse(
                            errorNumber = 6000,
                            errorMessage = "No saved jokes found. Save some jokes first!",
                            errorCause = "Database is empty"
                        )
                    )
                }
            } catch (e: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 600,
                        errorMessage = "Failed to fetch saved joke: ${e.message}",
                        errorCause = e.cause?.message ?: "Database error"
                    )
                )
            }
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return withContext(Dispatchers.IO) {
            try {
                // Convert http to https before saving
                val secureDuckImageUrl = convertHttpToHttps(funnyJokeEntity.duck_image)
                val entityToSave = funnyJokeEntity.copy(duck_image = secureDuckImageUrl)

                val id = funnyJokeDao.insertJoke(entityToSave)
                Either.success(
                    entityToSave.copy(id = id.toInt())
                )
            } catch (e: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 123,
                        errorMessage = "Failed to save joke: ${e.message}",
                        errorCause = e.cause?.message ?: "Database error"
                    )
                )
            }
        }
    }

    /**
     * Converts HTTP URL to HTTPS
     */
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}