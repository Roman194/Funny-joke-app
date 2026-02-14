package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FunnyJokeDao {

    @Insert
    suspend fun insertJoke(joke: FunnyJokeEntity): Long

    @Query("SELECT * FROM funny_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?

    @Query("SELECT COUNT(*) FROM funny_jokes")
    suspend fun getJokesCount(): Int

    @Query("SELECT * FROM funny_jokes")
    fun getAllJokes(): Flow<List<FunnyJokeEntity>>
}


