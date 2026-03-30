package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.SavedJokesDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

//Qoder 3rd prompt 2nd attempt
/**
 * Код запускается, но любая попытка взаимодействия с БД заканчивается следующей ошибкой:
 * "java.lang.IllegalStateException: Room cannot verify the data integrity. Looks like you've
 * changed schema but forgot to update the version number. You can simply fix this by increasing the
 * version number. Expected identity hash: cc43a97e05595b13e10cf8e0c2bc5441, found:
 * 7e51b38e74dec6241d04f5a46b83b8fa"
 */
@Singleton
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val savedJokesDao: SavedJokesDao
) : FunnyJokeRepository {

    companion object {
        private const val ERROR_NO_SAVED_JOKES = 6000
        private const val ERROR_NETWORK = 7000
        private const val ERROR_API = 7001
        private const val ERROR_DATABASE = 8000
    }

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> = coroutineScope {
        try {
            // Make parallel API calls for joke and duck image
            val jokeDeferred = async { humorApiService.getRandomJoke(apiKey = BuildConfig.HUMOR_API_KEY) }
            val duckDeferred = async { duckApiService.getRandomDuckImage() }

            val jokeResponse = jokeDeferred.await()
            val duckResponse = duckDeferred.await()

            // Process joke response
            if (!jokeResponse.isSuccessful) {
                return@coroutineScope Either.fail(
                    ErrorResponse(
                        errorNumber = ERROR_NETWORK,
                        errorMessage = "Failed to fetch joke",
                        errorCause = "HTTP ${jokeResponse.code()}: ${jokeResponse.message()}"
                    )
                )
            }

            val jokeBody = jokeResponse.body()
            if (jokeBody == null || jokeBody.error || jokeBody.joke.isBlank()) {
                return@coroutineScope Either.fail(
                    ErrorResponse(
                        errorNumber = ERROR_API,
                        errorMessage = jokeBody?.message ?: "Failed to get joke from API",
                        errorCause = "API returned error or empty joke"
                    )
                )
            }

            // Process duck image response
            if (!duckResponse.isSuccessful) {
                return@coroutineScope Either.fail(
                    ErrorResponse(
                        errorNumber = ERROR_NETWORK,
                        errorMessage = "Failed to fetch duck image",
                        errorCause = "HTTP ${duckResponse.code()}: ${duckResponse.message()}"
                    )
                )
            }

            val duckBody = duckResponse.body()
            if (duckBody == null || duckBody.url.isBlank()) {
                return@coroutineScope Either.fail(
                    ErrorResponse(
                        errorNumber = ERROR_API,
                        errorMessage = "Failed to get duck image URL",
                        errorCause = "API returned empty duck image URL"
                    )
                )
            }

            // Convert http to https for duck image URL
            val secureDuckUrl = convertHttpToHttps(duckBody.url)

            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeBody.joke,
                    currentDuckImage = secureDuckUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = ERROR_NETWORK,
                    errorMessage = "Network error occurred",
                    errorCause = e.message ?: "Unknown network error"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val savedJoke = savedJokesDao.getRandomJoke()
            
            if (savedJoke == null) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = ERROR_NO_SAVED_JOKES,
                        errorMessage = "No saved jokes found",
                        errorCause = "You haven't saved any jokes yet. Save a joke first to view it later!"
                    )
                )
            } else {
                // Convert http to https for saved duck image URL as well
                val secureDuckUrl = convertHttpToHttps(savedJoke.duck_image)
                Either.success(
                    savedJoke.copy(duck_image = secureDuckUrl)
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = ERROR_DATABASE,
                    errorMessage = "Failed to get saved joke",
                    errorCause = e.message ?: "Database error"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val insertedId = savedJokesDao.saveJoke(funnyJokeEntity)
            Either.success(
                funnyJokeEntity.copy(id = insertedId.toInt())
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = ERROR_DATABASE,
                    errorMessage = "Failed to save joke",
                    errorCause = e.message ?: "Database error"
                )
            )
        }
    }

    /**
     * Converts HTTP URL to HTTPS URL for duck images.
     * Duck API may return http:// URLs which are not secure.
     */
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}
