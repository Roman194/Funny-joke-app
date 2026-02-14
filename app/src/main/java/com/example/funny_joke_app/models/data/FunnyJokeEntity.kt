package com.example.funny_joke_app.models.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.funny_joke_app.models.FunnyJokeUI

@Entity(tableName = FunnyJokeDatabase.DATABASE_NAME)

data class FunnyJokeEntity(
    @PrimaryKey(autoGenerate = true)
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
