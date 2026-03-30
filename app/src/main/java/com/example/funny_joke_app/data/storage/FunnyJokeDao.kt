package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface FunnyJokeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: FunnyJokeEntity)

    @Query("SELECT * FROM funny_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?

    @Query("SELECT COUNT(*) FROM funny_jokes")
    suspend fun getJokeCount(): Int

    @Query("SELECT * FROM funny_jokes")
    suspend fun getAllJokes(): List<FunnyJokeEntity>
}
