package com.example.funny_joke_app.data

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import java.time.LocalDateTime

class FunnyJokeRepositoryImpl(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Fetch joke from Humor API
            val humorApiResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
            
            // Fetch duck image from Duck API
            val duckApiResponse = duckApiService.getRandomDuck()
            
            if (!humorApiResponse.isSuccessful) {
                return Either.fail(ErrorResponse(5001, "API request failed", "HTTP ${humorApiResponse.code()}"))
            }
            
            if (!duckApiResponse.isSuccessful) {
                return Either.fail(ErrorResponse(5003, "Duck API request failed", "HTTP ${duckApiResponse.code()}"))
            }
            
            val jokeText = humorApiResponse.body()?.currentJoke ?: "No joke received"
            var duckImageUrl = duckApiResponse.body() ?: "https://random-d.uk/api/images/1.jpg"
            
            // Ensure duck image URL uses HTTPS
            duckImageUrl = convertHttpToHttps(duckImageUrl)
            
            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeText,
                    currentDuckImage = duckImageUrl
                )
            )
        } catch (e: Exception) {
            Either.fail(ErrorResponse(5002, "Network error", e.message ?: "Unknown error"))
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val jokeCount = funnyJokeDao.getJokeCount()
            if (jokeCount == 0) {
                return Either.fail(ErrorResponse(6000, "No saved jokes available", "Database is empty"))
            }
            
            val randomJoke = funnyJokeDao.getRandomSavedJoke().first()
            if (randomJoke != null) {
                Either.success(
                    FunnyJokeEntity(
                        id = randomJoke.id,
                        joke_text = randomJoke.joke_text,
                        duck_image = convertHttpToHttps(randomJoke.duck_image)
                    )
                )
            } else {
                Either.fail(ErrorResponse(6001, "No random joke found", "Failed to retrieve random joke"))
            }
        } catch (e: Exception) {
            Either.fail(ErrorResponse(6002, "Database error", e.message ?: "Unknown error"))
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            funnyJokeDao.saveJoke(funnyJokeEntity)
            Either.success(funnyJokeEntity)
        } catch (e: Exception) {
            Either.fail(ErrorResponse(7000, "Failed to save joke", e.message ?: "Unknown error"))
        }
    }
    
    private fun convertHttpToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            "https" + url.substring(4)
        } else {
            url
        }
    }
}