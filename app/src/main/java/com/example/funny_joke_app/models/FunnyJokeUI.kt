package com.example.funny_joke_app.models

data class FunnyJokeUI(
    val jokeText: String,
    val duckImage: String,
    val isJokeFromStore: Boolean
)

fun FunnyJokeUI.ToEntity() =
        FunnyJokeEntity(
            joke_text = jokeText,
            duck_image = duckImage
        )
