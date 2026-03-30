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
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject
import kotlin.coroutines.resume

//Sweep 3rd prompt 2nd attempt
/**
 * Не могу собрать проект. Возникает следующая ошибка: An exception occurred applying plugin request
 * [id: 'org.jetbrains.kotlin.android', version: '2.0.21']
 * > Failed to apply plugin 'org.jetbrains.kotlin.android'.
 *    > Cannot add extension with name 'kotlin', as there is an extension already registered with
 *    that name.
 * Этот плагин точно нужно подключить в проект или для чего ты его добавил?
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return withContext(Dispatchers.IO) {
            // Fetch joke from Humor API
            val jokeResult = fetchJokeFromApi()

            when (jokeResult) {
                is Either.Fail -> jokeResult
                is Either.Success -> {
                    // Fetch duck image from Duck API
                    val duckResult = fetchDuckImageFromApi()

                    when (duckResult) {
                        is Either.Fail -> duckResult
                        is Either.Success -> {
                            // Convert http to https for duck image URL
                            val secureImageUrl = convertHttpToHttps(duckResult.value)

                            Either.success(
                                FunnyJokeDTO(
                                    currentJoke = jokeResult.value,
                                    currentDuckImage = secureImageUrl
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return withContext(Dispatchers.IO) {
            try {
                val savedJoke = funnyJokeDao.getRandomJoke()

                if (savedJoke != null) {
                    Either.success(savedJoke)
                } else {
                    Either.fail(
                        ErrorResponse(
                            errorNumber = 6000,
                            errorMessage = "No saved jokes found!\nSave some jokes first to view them here.",
                            errorCause = "The local database is empty."
                        )
                    )
                }
            } catch (e: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6001,
                        errorMessage = "Failed to fetch saved joke.",
                        errorCause = e.message ?: "Unknown database error."
                    )
                )
            }
        }


    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return withContext(Dispatchers.IO) {
            try {
                val insertedId = funnyJokeDao.insertJoke(funnyJokeEntity)

                Either.success(
                    funnyJokeEntity.copy(id = insertedId.toInt())
                )
            } catch (e: Exception) {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6002,
                        errorMessage = "Failed to save joke.",
                        errorCause = e.message ?: "Unknown database error."
                    )
                )
            }
        }
    }

    /**
     * Fetches a random joke from Humor API
     * @return Either containing joke text or error
     */
    private suspend fun fetchJokeFromApi(): Either<ErrorResponse, String> {
        return suspendCancellableCoroutine { continuation ->
            val call = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)

            call.enqueue(object : Callback<Either<ErrorResponse, com.example.funny_joke_app.models.data.HumorJokeResponse>> {
                override fun onResponse(
                    call: Call<Either<ErrorResponse, com.example.funny_joke_app.models.data.HumorJokeResponse>>,
                    response: Response<Either<ErrorResponse, com.example.funny_joke_app.models.data.HumorJokeResponse>>
                ) {
                    val result = response.body()
                    if (result != null) {
                        when (result) {
                            is Either.Fail -> continuation.resume(Either.fail(result.value))
                            is Either.Success -> continuation.resume(Either.success(result.value.joke))
                        }
                    } else {
                        continuation.resume(
                            Either.fail(
                                ErrorResponse(
                                    errorNumber = response.code(),
                                    errorMessage = "Failed to fetch joke from server.",
                                    errorCause = "Empty response body."
                                )
                            )
                        )
                    }
                }

                override fun onFailure(
                    call: Call<Either<ErrorResponse, com.example.funny_joke_app.models.data.HumorJokeResponse>>,
                    t: Throwable
                ) {
                    continuation.resume(
                        Either.fail(
                            ErrorResponse(
                                errorNumber = 700,
                                errorMessage = "Network error while fetching joke.",
                                errorCause = t.message ?: "Unknown network error."
                            )
                        )
                    )
                }
            })

            continuation.invokeOnCancellation {
                call.cancel()
            }
        }
    }

    /**
     * Fetches a random duck image URL from Duck API
     * @return Either containing image URL or error
     */
    private suspend fun fetchDuckImageFromApi(): Either<ErrorResponse, String> {
        return suspendCancellableCoroutine { continuation ->
            val call = duckApiService.getRandomDuckImage()

            call.enqueue(object : Callback<Either<ErrorResponse, com.example.funny_joke_app.models.data.DuckImageResponse>> {
                override fun onResponse(
                    call: Call<Either<ErrorResponse, com.example.funny_joke_app.models.data.DuckImageResponse>>,
                    response: Response<Either<ErrorResponse, com.example.funny_joke_app.models.data.DuckImageResponse>>
                ) {
                    val result = response.body()
                    if (result != null) {
                        when (result) {
                            is Either.Fail -> continuation.resume(Either.fail(result.value))
                            is Either.Success -> continuation.resume(Either.success(result.value.url))
                        }
                    } else {
                        continuation.resume(
                            Either.fail(
                                ErrorResponse(
                                    errorNumber = response.code(),
                                    errorMessage = "Failed to fetch duck image from server.",
                                    errorCause = "Empty response body."
                                )
                            )
                        )
                    }
                }

                override fun onFailure(
                    call: Call<Either<ErrorResponse, com.example.funny_joke_app.models.data.DuckImageResponse>>,
                    t: Throwable
                ) {
                    continuation.resume(
                        Either.fail(
                            ErrorResponse(
                                errorNumber = 700,
                                errorMessage = "Network error while fetching duck image.",
                                errorCause = t.message ?: "Unknown network error."
                            )
                        )
                    )
                }
            })

            continuation.invokeOnCancellation {
                call.cancel()
            }
        }
    }

    /**
     * Converts HTTP URL to HTTPS for security
     * Duck API may return http URLs which are not acceptable for this project
     * @param url The original URL that may use http protocol
     * @return URL with https protocol
     */
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}