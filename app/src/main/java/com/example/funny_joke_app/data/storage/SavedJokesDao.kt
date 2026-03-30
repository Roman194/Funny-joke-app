package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface SavedJokesDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveJoke(joke: FunnyJokeEntity): Long
    
    @Query("SELECT * FROM saved_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?
    
    @Query("SELECT * FROM saved_jokes WHERE id = :id")
    suspend fun getJokeById(id: Int): FunnyJokeEntity?
    
    @Query("SELECT COUNT(*) FROM saved_jokes")
    suspend fun getJokesCount(): Int
    
    @Query("DELETE FROM saved_jokes WHERE id = :id")
    suspend fun deleteJokeById(id: Int): Int
    
    @Query("DELETE FROM saved_jokes")
    suspend fun deleteAllJokes(): Int
}
