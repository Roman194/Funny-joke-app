package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface FunnyJokeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: FunnyJokeEntity): Long

    @Query("SELECT * FROM funny_joke_entity ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?

    @Query("SELECT COUNT(*) FROM funny_joke_entity")
    suspend fun getJokeCount(): Int
}