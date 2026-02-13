package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.ErrorResponse
import com.example.funny_joke_app.models.FunnyJokeDTO
import com.example.funny_joke_app.models.FunnyJokeEntity
import kotlinx.coroutines.delay
import java.time.LocalDateTime

class FunnyJokeRepositoryImpl(): FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {

        delay(1000L); // Simulate network delay

        val currentDateTime = LocalDateTime.now().second
        if (currentDateTime % 2 == 1){
            return Either.success(
                FunnyJokeDTO(
                    currentJoke = "Why did the duck cross the road? To get to the other side!",
                    currentDuckImage = "https://kartinki.pics/uploads/posts/2022-03/1646974026_3-kartinkin-net-p-kartinki-dedpula-3.jpg"
                )
            )


        } else{
               return Either.fail(
                     ErrorResponse(
                         errorNumber = 456789 ,
                         errorMessage = "Failed to fetch joke. Please try again.",
                         errorCause = "Network error or server issue."
                     )
               )
        }


    }

    override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
        delay(1000L) // Simulate database delay

        val currentDateTime = LocalDateTime.now().second
        if (currentDateTime % 2 == 1) {
            return Either.success(
                FunnyJokeEntity(
                    id = 1,
                    joke_text = "Why did the duck cross the road? To get to the other side! :)",
                    duck_image = "https://random-d.uk/api/333.jpg"
                )
            )
        }else{
            return Either.fail(
                ErrorResponse(
                    errorNumber = 123456,
                    errorMessage = "Failed to fetch saved joke. Please try again.",
                    errorCause = "Database error or no saved jokes found."
                )
            )
        }

    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        delay(800L) // Simulate database delay

        val currentDateTime = LocalDateTime.now().second
        if (currentDateTime % 2 == 1) {
            return Either.success(
                FunnyJokeEntity(
                    id = 1,
                    joke_text = "Why did the duck cross the road? To get to the other side! :)",
                    duck_image = "https://random-d.uk/api/52.gif"
                )
            )
        }else{
            return Either.fail(
                ErrorResponse(
                    errorNumber = 123,
                    errorMessage = "Failed to save joke. Please try again.",
                    errorCause = "Database error."
                )
            )
        }
    }

}