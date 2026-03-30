package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.funny_joke_app.models.data.JokeEntity

@Dao
interface JokeDao {
    
    @Insert
    suspend fun insertJoke(joke: JokeEntity): Long
    
    @Query("SELECT * FROM saved_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): JokeEntity?
    
    @Query("SELECT COUNT(*) FROM saved_jokes")
    suspend fun getJokesCount(): Int
    
    @Query("SELECT * FROM saved_jokes")
    suspend fun getAllJokes(): List<JokeEntity>
}
