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
            val duckResponse = duckApiService.getRandomDuck()
            
            val secureDuckUrl = convertToHttps(duckResponse.url)
            
            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeResponse.joke,
                    currentDuckImage = secureDuckUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 1,
                    errorMessage = "Failed to fetch joke: ${e.message}",
                    errorCause = e.stackTraceToString()
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val savedJoke = funnyJokeDao.getRandomJoke()
            if (savedJoke != null) {
                Either.success(savedJoke)
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found ): \r\nSave something first to get saved jokes",
                        errorCause = "Database is empty."
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 2,
                    errorMessage = "Failed to fetch saved joke: ${e.message}",
                    errorCause = e.stackTraceToString()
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
                    errorNumber = 3,
                    errorMessage = "Failed to save joke: ${e.message}",
                    errorCause = e.stackTraceToString()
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
