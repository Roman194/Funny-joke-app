package com.example.funny_joke_app.models.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "funny_jokes")
import com.example.funny_joke_app.models.FunnyJokeUI

data class FunnyJokeEntity(
    val id: Int = 0,
    val joke_text: String,
    val duck_image: String
)

fun FunnyJokeEntity.ToUI() =
    FunnyJokeUI(
        jokeText = joke_text,
        duckImage = duck_image,
        isJokeFromStore = true
    )
