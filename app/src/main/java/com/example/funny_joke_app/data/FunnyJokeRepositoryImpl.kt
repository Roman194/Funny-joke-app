package com.example.funny_joke_app.data

import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeDTO
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.delay
import java.time.LocalDateTime

//Qodo GPT 3rd prompt 1st attempt
/**
 * Не могу протестировать, так как Qodo не даёт возможность создать новый чат, а истории в этом проекте нет.
 * Созданный чат для тестирования не имеет доступа к созданию/редактированию файлов
 */
class FunnyJokeRepositoryImpl(): FunnyJokeRepository {
    override suspend fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
        //TODO: Implement actual network call to fetch a new joke from an API (https://api.humorapi.com/jokes/random). Don't
        // forget to include the required API key in the request query parameters for authentication (BuildConfig.HUMOR_API_KEY)

        //TODO: Implement actual network call to fetch a new duck image from an API (https://random-d.uk/api/random or https://random-d.uk/api/randomimg)
        // and include the image URL in the returned FunnyJokeDTO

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
        //TODO: Implement actual database call to fetch a random saved joke from local storage (Room database)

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
                    errorNumber = 600,
                    errorMessage = "No saved jokes found ): \r\nSave something first to get saved jokes",//Failed to fetch saved joke. Please try again.
                    errorCause = "Database error."
                )
            )
        }

    }

    override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): Either<ErrorResponse, FunnyJokeEntity> {
        //TODO: Implement actual database call to save the provided joke with duck image to local storage (Room database)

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
