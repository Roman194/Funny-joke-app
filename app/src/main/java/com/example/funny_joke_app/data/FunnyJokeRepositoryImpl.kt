package com.example.funny_joke_app.data

import android.content.Context
import android.util.Log
import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.network.NetworkUrlUtil
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.data.storage.toRoomEntity
import com.example.funny_joke_app.data.storage.toDomainEntity
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject

class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao,
    private val context: Context
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        return try {
            // Получаем шутку с Humor API
            val jokeResponse = humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)

            // Получаем случайное изображение утки с Duck API
            val duckResponse = duckApiService.getRandomDuckImage()

            // Преобразуем URL изображения с http на https
            val httpsImageUrl = NetworkUrlUtil.convertDuckImageUrlToHttps(duckResponse.url)

            Either.success(
                FunnyJokeDTO(
                    currentJoke = jokeResponse.joke,
                    currentDuckImage = httpsImageUrl
                )
            )
        } catch (exception: Exception) {
            Log.e("FunnyJokeRepository", "Error fetching new joke", exception)
            Either.fail(
                ErrorResponse(
                    errorNumber = 700,
                    errorMessage = "Failed to fetch joke. Please try again.",
                    errorCause = exception.message ?: "Network error or server issue."
                )
            )
        }
    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            // Проверяем наличие сохраненных шуток в БД
            val jokesCount = funnyJokeDao.getJokesCount()

            if (jokesCount == 0) {
                return Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found.",
                        errorCause = "Save something first to get saved jokes."
                    )
                )
            }

            // Получаем случайную сохраненную шутку
            val savedJoke = funnyJokeDao.getRandomJoke()

            if (savedJoke != null) {
                Either.success(savedJoke.toDomainEntity())
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found.",
                        errorCause = "Database error."
                    )
                )
            }
        } catch (exception: Exception) {
            Log.e("FunnyJokeRepository", "Error fetching saved joke", exception)
            Either.fail(
                ErrorResponse(
                    errorNumber = 600,
                    errorMessage = "Failed to fetch saved joke. Please try again.",
                    errorCause = exception.message ?: "Database error."
                )
            )
        }
    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        return try {
            val roomEntity = funnyJokeEntity.toRoomEntity()
            val insertedId = funnyJokeDao.insertJoke(roomEntity)

            // Возвращаем сохраненную сущность с обновленным ID
            val savedEntity = funnyJokeEntity.copy(id = insertedId.toInt())
            Either.success(savedEntity)
        } catch (exception: Exception) {
            Log.e("FunnyJokeRepository", "Error saving joke", exception)
            Either.fail(
                ErrorResponse(
                    errorNumber = 500,
                    errorMessage = "Failed to save joke. Please try again.",
                    errorCause = exception.message ?: "Database error."
                )
            )
        }
    }

}