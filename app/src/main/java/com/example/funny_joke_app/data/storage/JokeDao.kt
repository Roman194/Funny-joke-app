package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface JokeDao {
    @Query("SELECT * FROM jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: FunnyJokeEntity): Long

    @Query("SELECT COUNT(*) FROM jokes")
    suspend fun getJokeCount(): Int
}
