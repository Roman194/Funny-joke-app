package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FunnyJokeDao {
    @Insert
    suspend fun insertJoke(joke: FunnyJokeRoomEntity): Long

    @Query("SELECT * FROM funny_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeRoomEntity?

    @Query("SELECT COUNT(*) FROM funny_jokes")
    suspend fun getJokesCount(): Int
}

