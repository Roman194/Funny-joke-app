package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

//Cilo code 3rd prompt 3rd attempt
/**
 * "com.squareup.moshi.JsonEncodingException: Use JsonReader.setLenient(true) to accept malformed
 * JSON at path $"
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao,
    private val humorApiKey: String
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Fetch joke from Humor API as raw JSON string
            val jokeJsonResponse = humorApiService.getRandomJoke(apiKey = humorApiKey)
            
            // Parse the joke text from JSON
            val jokeText = extractJokeText(jokeJsonResponse)
            
            // Fetch duck image from Duck API as raw JSON string
            val duckJsonResponse = duckApiService.getRandomDuckImage()
            
            // Parse the duck URL from JSON
            val duckUrl = extractDuckUrl(duckJsonResponse)
            
            // Convert http to https for duck image URL
            val secureDuckImageUrl = convertHttpToHttps(duckUrl)
            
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
     * Extracts the joke text from Humor API JSON response
     * Expected format: {"id":123,"joke":"text","category":"..."}
     */
    private fun extractJokeText(jsonString: String): String {
        // Try to extract "joke" field using regex
        val jokePattern = Regex(""""joke"\s*:\s*"((?:[^"\\]|\\.)*)"""")
        val match = jokePattern.find(jsonString)
        
        if (match != null) {
            // Unescape the string (handle common escape sequences)
            return match.groupValues[1]
                .replace("\\\"", "\"")
                .replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t")
        }
        
        throw Exception("Failed to extract joke text from response")
    }

    /**
     * Extracts the duck image URL from Duck API JSON response
     * Expected format: {"url":"http://...","message":"...","status":200}
     */
    private fun extractDuckUrl(jsonString: String): String {
        val urlPattern = Regex(""""url"\s*:\s*"([^"]+)"""")
        val match = urlPattern.find(jsonString)
        
        if (match != null) {
            return match.groupValues[1]
        }
        
        throw Exception("Failed to extract duck URL from response")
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
