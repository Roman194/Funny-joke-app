package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject
import javax.inject.Singleton

//Cline 3rd prompt 3rd attempt
/**
 * Работа с API всё ещё не происходит должным образом. Возникает следующая ошибка.
 * "com.squareup.moshi.JsonDataException: Required value 'category' missing at $"
 */
@Singleton
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    /**
     * Converts HTTP URL to HTTPS URL
     */
    private fun convertToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Fetch joke from Humor API
            val humorResponse = humorApiService.getRandomJoke(
                apiKey = BuildConfig.HUMOR_API_KEY
            )

            // Validate joke response
            val jokeText = humorResponse.joke
            if (jokeText.isNullOrBlank()) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 701,
                        errorMessage = "Received empty joke from API",
                        errorCause = "API returned empty joke"
                    )
                )
            }

            // Fetch duck image from Duck API
            val duckResponse = duckApiService.getRandomDuckImageUrl()

            // Validate duck response
            val duckImageUrl = duckResponse.url
            if (duckImageUrl.isNullOrBlank()) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 702,
                        errorMessage = "Failed to get duck image: ${duckResponse.message ?: "Unknown error"}",
                        errorCause = "Duck API returned empty URL"
                    )
                )
            }

            // Convert duck image URL from HTTP to HTTPS
            val secureDuckImageUrl = convertToHttps(duckImageUrl)

            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeText,
                    currentDuckImage = secureDuckImageUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to fetch joke: ${e.message}",
                    errorCause = "Network error or server issue"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val jokeCount = funnyJokeDao.getJokeCount()

            if (jokeCount == 0) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found. Save something first!",
                        errorCause = "Database is empty"
                    )
                )
            }

            val savedJoke = funnyJokeDao.getRandomJoke()

            if (savedJoke != null) {
                // Convert duck image URL from HTTP to HTTPS
                val secureDuckImageUrl = convertToHttps(savedJoke.duck_image)
                Either.success(
                    FunnyJokeEntity(
                        id = savedJoke.id,
                        joke_text = savedJoke.joke_text,
                        duck_image = secureDuckImageUrl
                    )
                )
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found. Save something first!",
                        errorCause = "Failed to retrieve joke from database"
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 600,
                    errorMessage = "Failed to fetch saved joke: ${e.message}",
                    errorCause = "Database error"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            // Convert duck image URL from HTTP to HTTPS before saving
            val secureDuckImageUrl = convertToHttps(funnyJokeEntity.duck_image)

            val entityToSave = FunnyJokeEntity(
                id = 0, // Room will auto-generate the ID
                joke_text = funnyJokeEntity.joke_text,
                duck_image = secureDuckImageUrl
            )

            funnyJokeDao.insertJoke(entityToSave)

            // Fetch the saved entity back to get the generated ID
            val savedJoke = funnyJokeDao.getRandomJoke()

            if (savedJoke != null) {
                Either.success(savedJoke)
            } else {
                // If we can't fetch back, return what we saved (without ID)
                Either.success(entityToSave)
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 123,
                    errorMessage = "Failed to save joke: ${e.message}",
                    errorCause = "Database error"
                )
            )
        }
    }
}