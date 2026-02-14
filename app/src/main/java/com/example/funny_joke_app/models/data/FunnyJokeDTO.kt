package com.example.funny_joke_app.models.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json

import com.example.funny_joke_app.models.FunnyJokeUI

data class FunnyJokeDTO(
    val currentJoke: String,
    val currentDuckImage: String
)

fun FunnyJokeDTO.ToUI() =
    FunnyJokeUI(
        jokeText = currentJoke,
        duckImage = currentDuckImage,
        isJokeFromStore = false
    )
