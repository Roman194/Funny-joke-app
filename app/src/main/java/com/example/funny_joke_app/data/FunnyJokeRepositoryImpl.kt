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

class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            val jokeResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
            val duckResponse = duckApiService.getRandomDuckImage()

            val jokeText = when {
                !jokeResponse.joke.isNullOrEmpty() -> jokeResponse.joke
                !jokeResponse.setup.isNullOrEmpty() && !jokeResponse.delivery.isNullOrEmpty() ->
                    "${jokeResponse.setup}\n\n${jokeResponse.delivery}"
                !jokeResponse.setup.isNullOrEmpty() -> jokeResponse.setup
                else -> throw Exception("No joke content in response")
            }

            val duckImageUrl = convertHttpToHttps(duckResponse.url)

            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeText,
                    currentDuckImage = duckImageUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 4000,
                    errorMessage = "Failed to fetch joke. Please try again.",
                    errorCause = "Network error or server issue: ${e.message}"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val jokesCount = funnyJokeDao.getJokesCount()

            if (jokesCount == 0) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found. Save something first to get saved jokes.",
                        errorCause = "Database is empty."
                    )
                )
            }

            val randomJoke = funnyJokeDao.getRandomJoke()

            randomJoke?.let {
                Either.success(it)
            } ?: Either.fail(
                ErrorResponse(
                    errorNumber = 6000,
                    errorMessage = "No saved jokes found. Save something first to get saved jokes.",
                    errorCause = "Database is empty."
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 5000,
                    errorMessage = "Failed to fetch saved joke. Please try again.",
                    errorCause = "Database error: ${e.message}"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val entityId = funnyJokeDao.insertJoke(funnyJokeEntity)

            if (entityId > 0) {
                Either.success(
                    funnyJokeEntity.copy(id = entityId.toInt())
                )
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 5000,
                        errorMessage = "Failed to save joke. Please try again.",
                        errorCause = "Database error: Failed to insert joke."
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 5000,
                    errorMessage = "Failed to save joke. Please try again.",
                    errorCause = "Database error: ${e.message}"
                )
            )
        }
    }

    /**
     * Converts HTTP URL to HTTPS URL for duck images
     */
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}