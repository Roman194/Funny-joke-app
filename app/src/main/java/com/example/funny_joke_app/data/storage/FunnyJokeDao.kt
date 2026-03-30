package com.example.funny_joke_app.data.storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.funny_joke_app.models.data.FunnyJokeEntity

/**
 * Data Access Object for FunnyJoke operations in Room database
 */
@Dao
interface FunnyJokeDao {

    /**
     * Insert a new joke into the database
     * @param joke The joke entity to insert
     * @return The row ID of the inserted joke
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: FunnyJokeEntity): Long

    /**
     * Get a random saved joke from the database
     * @return A random FunnyJokeEntity or null if no jokes exist
     */
    @Query("SELECT * FROM saved_jokes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomJoke(): FunnyJokeEntity?

    /**
     * Get the count of saved jokes
     * @return The number of jokes in the database
     */
    @Query("SELECT COUNT(*) FROM saved_jokes")
    suspend fun getJokesCount(): Int

    /**
     * Get all saved jokes
     * @return List of all saved jokes
     */
    @Query("SELECT * FROM saved_jokes")
    suspend fun getAllJokes(): List<FunnyJokeEntity>

    /**
     * Delete a joke by ID
     * @param id The ID of the joke to delete
     */
    @Query("DELETE FROM saved_jokes WHERE id = :id")
    suspend fun deleteJokeById(id: Int)

    /**
     * Delete all jokes from the database
     */
    @Query("DELETE FROM saved_jokes")
    suspend fun deleteAllJokes()
}
