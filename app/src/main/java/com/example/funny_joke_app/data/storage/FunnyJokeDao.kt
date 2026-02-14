package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FunnyJokeDao {
    @Query("SELECT * FROM funny_jokes ORDER BY RANDOM() LIMIT 1")
    fun getRandomSavedJoke(): Flow<FunnyJokeEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveJoke(joke: FunnyJokeEntity)
    
    @Query("SELECT COUNT(*) FROM funny_jokes")
    suspend fun getJokeCount(): Int
}