package com.example.funny_joke_app.models.data

import com.example.funny_joke_app.models.FunnyJokeUI

data class FunnyJokeDTO(
    val currentJoke: String,
    val currentDuckImage: String
)

fun FunnyJokeDTO.toUIModel() =
    FunnyJokeUI(
        jokeText = currentJoke,
        duckImage = currentDuckImage,
        isJokeFromStore = false
    )
