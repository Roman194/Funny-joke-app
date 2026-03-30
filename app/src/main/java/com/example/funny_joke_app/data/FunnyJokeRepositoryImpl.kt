package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import com.example.funny_joke_app.data.network.ApiClient
import com.example.funny_joke_app.data.storage.JokeDao
import com.example.funny_joke_app.models.data.JokeEntity as StorageJokeEntity
import com.example.funny_joke_app.BuildConfig
import javax.inject.Inject
import javax.inject.Singleton

//Cascade 3rd prompt 2nd attempt
/**
 * Не работает получение данных из интернета. Возникает 404-я ошибка при попытке получить изображение
 * утки. Исправь это пожалуйста. Также хочу обратить внимание, что все data-классы должны находиться
 * в папке models/data. Перенеси все data-классы в эту директорию
 */
@Singleton
class FunnyJokeRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
    private val jokeDao: JokeDao
) : FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            val humorResponse = apiClient.humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
            val duckResponse = apiClient.duckApiService.getRandomDuckImage()
            
            val httpsDuckImage = convertHttpToHttps(duckResponse.url)
            
            Either.success(
                FunnyJokeDTO(
                    currentJoke = humorResponse.joke,
                    currentDuckImage = httpsDuckImage
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 456789,
                    errorMessage = "Failed to fetch joke. Please try again.",
                    errorCause = "Network error or server issue: ${e.message}"
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val jokesCount = jokeDao.getJokesCount()
            
            if (jokesCount == 0) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found. Save something first to get saved jokes.",
                        errorCause = "Database is empty."
                    )
                )
            }
            
            val randomJoke = jokeDao.getRandomJoke()
            
            randomJoke?.let {
                Either.success(
                    FunnyJokeEntity(
                        id = it.id,
                        joke_text = it.jokeText,
                        duck_image = it.duckImage
                    )
                )
            } ?: run {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found. Save something first to get saved jokes.",
                        errorCause = "Database is empty."
                    )
                )
            }
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 600,
                    errorMessage = "Failed to fetch saved joke. Please try again.",
                    errorCause = "Database error: ${e.message}"
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val jokeToSave = StorageJokeEntity(
                jokeText = funnyJokeEntity.joke_text,
                duckImage = funnyJokeEntity.duck_image
            )
            
            val insertedId = jokeDao.insertJoke(jokeToSave)
            
            Either.success(
                FunnyJokeEntity(
                    id = insertedId.toInt(),
                    joke_text = funnyJokeEntity.joke_text,
                    duck_image = funnyJokeEntity.duck_image
                )
            )
        } catch (e: Exception) {
            Either.fail(
                ErrorResponse(
                    errorNumber = 123,
                    errorMessage = "Failed to save joke. Please try again.",
                    errorCause = "Database error: ${e.message}"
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