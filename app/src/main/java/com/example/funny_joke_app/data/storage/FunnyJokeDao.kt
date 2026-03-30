package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface FunnyJokeDao {
    @Insert
    suspend fun insert(joke: FunnyJokeEntity): Long

    @Query("SELECT * FROM funny_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?
}
