package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Dao
interface FunnyJokeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveJoke(jokeEntity: FunnyJokeEntity)

    @Query("SELECT * FROM jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomSavedJoke(): Either<ErrorResponse, FunnyJokeEntity>
}