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
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import retrofit2.await
import javax.inject.Inject

//Amazon q 3rd prompt 2nd attempt
/**
 * Возникает следующая ошибка сборки: hiltJavaCompileDebug - Could not find class file for
 * 'com.example.funny_joke_app.FunnyJokeApplication'.
 */
class FunnyJokeRepositoryImpl @Inject constructor(
    private val humorApiService: HumorApiService,
    private val duckApiService: DuckApiService,
    private val funnyJokeDao: FunnyJokeDao
) : FunnyJokeRepository {

    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> =
        withContext(Dispatchers.IO) {
            val jokeDeferred = async { humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY).await() }
            val duckDeferred = async { duckApiService.getRandomDuck().await() }

            val jokeResult = jokeDeferred.await()
            val duckResult = duckDeferred.await()

            if (jokeResult is Either.Fail) return@withContext jokeResult
            if (duckResult is Either.Fail) return@withContext duckResult

            val joke = (jokeResult as Either.Success).value.joke
            val duckUrl = toHttps((duckResult as Either.Success).value.url)

            Either.success(FunnyJokeDTO(currentJoke = joke, currentDuckImage = duckUrl))
        }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> =
        withContext(Dispatchers.IO) {
            val entity = funnyJokeDao.getRandomJoke()
            if (entity != null) {
                Either.success(entity)
            } else {
                Either.fail(
                    ErrorResponse(
                        errorNumber = 6000,
                        errorMessage = "No saved jokes found.\nSave something first to get saved jokes.",
                        errorCause = "Local storage is empty."
                    )
                )
            }
        }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> =
        withContext(Dispatchers.IO) {
            val id = funnyJokeDao.insert(funnyJokeEntity)
            Either.success(funnyJokeEntity.copy(id = id.toInt()))
        }

    private fun toHttps(url: String): String =
        if (url.startsWith("http://")) url.replaceFirst("http://", "https://") else url
}
