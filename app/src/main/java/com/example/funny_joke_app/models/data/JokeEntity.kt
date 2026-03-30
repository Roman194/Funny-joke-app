package com.example.funny_joke_app.models.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_jokes")
data class JokeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val jokeText: String,
    val duckImage: String
)
