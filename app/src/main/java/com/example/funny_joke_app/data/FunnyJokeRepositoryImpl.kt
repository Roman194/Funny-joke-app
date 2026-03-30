package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.JokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

//Zencoder 3rd prompt 1st attempt preview
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val jokeDao: JokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            val jokeResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
            val duckResponse = duckApiService.getRandomDuck()

            if (jokeResponse.isSuccessful && duckResponse.isSuccessful) {
                val joke = jokeResponse.body()?.joke ?: ""
                val duckUrl = duckResponse.body()?.url ?: ""
                val httpsDuckUrl = convertToHttps(duckUrl)

                Either.success(
                    FunnyJokeDTO(
                        currentJoke = joke,
                        currentDuckImage = httpsDuckUrl
                    )
                )
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 700,
                        errorMessage = "Failed to fetch joke or image.",
                        errorCause = "Network error: ${jokeResponse.code()} / ${duckResponse.code()}"
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Network error occurred.",
                    errorCause = e.message ?: "Unknown error"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val count = jokeDao.getJokeCount()
            if (count == 0) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found ):",
                        errorCause = "Save something first to get saved jokes"
                    )
                )
            } else {
                val joke = jokeDao.getRandomJoke()
                if (joke != null) {
                    Either.success(joke)
                } else {
                    Either.fail(
                        ErrorResponse(
                            errorNumber = 600,
                            errorMessage = "Failed to fetch saved joke.",
                            errorCause = "Database error."
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 600,
                    errorMessage = "Database error occurred.",
                    errorCause = e.message ?: "Unknown error"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            jokeDao.insertJoke(funnyJokeEntity)
            Either.success(funnyJokeEntity)
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 123,
                    errorMessage = "Failed to save joke.",
                    errorCause = e.message ?: "Unknown error"
                )
            )
        }
    }

    private fun convertToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}
