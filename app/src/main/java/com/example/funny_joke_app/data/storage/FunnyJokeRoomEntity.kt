package com.example.funny_joke_app.data.storage

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Entity(tableName = "funny_jokes")
data class FunnyJokeRoomEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val jokeText: String,
    val duckImageUrl: String
)

fun FunnyJokeRoomEntity.toDomainEntity(): FunnyJokeEntity {
    return FunnyJokeEntity(
        id = id,
        joke_text = jokeText,
        duck_image = duckImageUrl
    )
}

fun FunnyJokeEntity.toRoomEntity(): FunnyJokeRoomEntity {
    return FunnyJokeRoomEntity(
        id = id,
        jokeText = joke_text,
        duckImageUrl = duck_image
    )
}

