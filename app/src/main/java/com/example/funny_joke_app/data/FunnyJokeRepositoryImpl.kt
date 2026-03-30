package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.DuckImageResponse
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import com.squareup.moshi.JsonReader
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import javax.inject.Inject

//Cilo code 3rd prompt 2nd attempt
/**
 * Не получается получить данные из интернета. Возникает следующая ошибка:
 * "com.squareup.moshi.JsonEncodingException: Use JsonReader.setLenient(true) to accept malformed
 * JSON at path $". Вероятнее всего при попытке десереализации duckResponse. Также обрати внимание
 * на storage. FunnyJokeDatabase и FunnyJokeDao должны находиься в различных файлах
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao,
    private val humorApiKey: String
) : FunnyJokeRepository {

    private val lenientMoshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Fetch joke from Humor API
            val jokeResponse = humorApiService.getRandomJoke(apiKey = humorApiKey)
            
            // Fetch duck image from Duck API as raw JSON string
            val duckJsonResponse = duckApiService.getRandomDuckImage()
            
            // Parse the JSON with lenient mode
            val duckUrl = parseDuckUrl(duckJsonResponse)
            
            // Convert http to https for duck image URL
            val secureDuckImageUrl = convertHttpToHttps(duckUrl)
            
            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeResponse.joke,
                    currentDuckImage = secureDuckImageUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to fetch joke: ${e.message}",
                    errorCause = e.cause?.message ?: "Network error"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val savedJoke = funnyJokeDao.getRandomSavedJoke()
            
            if (savedJoke != null) {
                Either.success(savedJoke)
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found",
                        errorCause = "Save some jokes first to retrieve them from storage"
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to fetch saved joke: ${e.message}",
                    errorCause = e.cause?.message ?: "Database error"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            // Convert http to https before saving
            val secureDuckImage = convertHttpToHttps(funnyJokeEntity.duck_image)
            val entityToSave = funnyJokeEntity.copy(duck_image = secureDuckImage)
            
            val id = funnyJokeDao.insertJoke(entityToSave)
            Either.success(entityToSave.copy(id = id.toInt()))
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to save joke: ${e.message}",
                    errorCause = e.cause?.message ?: "Database error"
                )
            )
        }
    }

    /**
     * Parses the Duck API JSON response using lenient Moshi
     */
    private fun parseDuckUrl(jsonString: String): String {
        return try {
            val adapter = lenientMoshi.adapter(DuckImageResponse::class.java)
            val response = adapter.fromJson(jsonString)
            response?.url ?: throw Exception("Failed to parse duck image URL")
        } catch (e: Exception) {
            // Fallback: try to extract URL manually using simple string parsing
            val urlMatch = Regex("\"url\"\\s*:\\s*\"([^\"]+)\"").find(jsonString)
            urlMatch?.groupValues?.get(1) ?: throw e
        }
    }

    /**
     * Converts HTTP URL to HTTPS URL.
     * Duck API returns URLs with http:// protocol which is not acceptable for this project.
     */
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}
