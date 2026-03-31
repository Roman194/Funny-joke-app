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

//Claude 3rd prompt 1st attempt
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Fetch joke from Humor API
            val jokeResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)

            // Fetch duck image from Duck API
            val duckResponse = duckApiService.getRandomDuck()

            // Convert http to https
            val httpsImageUrl = convertHttpToHttps(duckResponse.url)

            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeResponse.joke,
                    currentDuckImage = httpsImageUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to fetch joke. Please try again.",
                    errorCause = e.message ?: "Network error or server issue."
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
                        errorMessage = "No saved jokes found ): \r\nSave something first to get saved jokes",
                        errorCause = "Database is empty."
                    )
                )
            }

            val joke = funnyJokeDao.getRandomJoke()

            if (joke != null) {
                Either.success(joke)
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found ): \r\nSave something first to get saved jokes",
                        errorCause = "Database error."
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 6001,
                    errorMessage = "Failed to fetch saved joke. Please try again.",
                    errorCause = e.message ?: "Database error."
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val id = funnyJokeDao.insertJoke(funnyJokeEntity)
            Either.success(funnyJokeEntity.copy(id = id.toInt()))
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 6002,
                    errorMessage = "Failed to save joke. Please try again.",
                    errorCause = e.message ?: "Database error."
                )
            )
        }
    }

    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}