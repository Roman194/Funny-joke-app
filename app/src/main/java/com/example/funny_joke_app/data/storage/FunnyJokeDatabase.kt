package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FunnyJokeDao {
    @Query("SELECT * FROM saved_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomSavedJoke(): FunnyJokeEntity?

    @Query("SELECT * FROM saved_jokes")
    fun getAllJokes(): Flow<List<FunnyJokeEntity>>

    @Query("SELECT COUNT(*) FROM saved_jokes")
    suspend fun getJokesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: FunnyJokeEntity): Long

    @Delete
    suspend fun deleteJoke(joke: FunnyJokeEntity)

    @Query("DELETE FROM saved_jokes")
    suspend fun deleteAllJokes()
}

@Database(
    entities = [FunnyJokeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FunnyJokeDatabase : RoomDatabase() {
    abstract fun funnyJokeDao(): FunnyJokeDao
}
