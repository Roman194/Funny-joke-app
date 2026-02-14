package com.example.funny_joke_app.models.data

import com.example.funny_joke_app.models.FunnyJokeUI

data class FunnyJokeEntity(
    val id: Int = 0,
    val joke_text: String = "",
    val duck_image: String = ""
)

fun FunnyJokeEntity.ToUI() =
    FunnyJokeUI(
        jokeText = joke_text,
        duckImage = duck_image,
        isJokeFromStore = true
    )
