package com.example.funny_joke_app.models.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.funny_joke_app.models.FunnyJokeUI

/**
 * Room Entity for storing jokes in local database
 */
@Entity(tableName = "saved_jokes")
data class FunnyJokeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "joke_text")
    val joke_text: String,

    @ColumnInfo(name = "duck_image")
    val duck_image: String
)

fun FunnyJokeEntity.ToUI() =
    FunnyJokeUI(
        jokeText = joke_text,
        duckImage = duck_image,
        isJokeFromStore = true
    )
