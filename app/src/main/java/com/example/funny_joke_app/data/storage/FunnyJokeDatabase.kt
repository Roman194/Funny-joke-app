package com.example.funny_joke_app.data.storage

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Database(
    entities = [FunnyJokeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FunnyJokeDatabase : RoomDatabase() {
    abstract fun funnyJokeDao(): FunnyJokeDao
    
    companion object {
        const val DATABASE_NAME = "funny_joke_database"
    }
}