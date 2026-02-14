package com.example.funny_joke_app.data.storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.funny_joke_app.models.data.FunnyJokeEntity

@Database(
    entities = [FunnyJokeEntity::class],
    version = 2,
    exportSchema = false
)
abstract class FunnyJokeDatabase : RoomDatabase() {
    abstract fun funnyJokeDao(): FunnyJokeDao

    companion object {
        @Volatile
        private var INSTANCE: FunnyJokeDatabase? = null

        fun getDatabase(context: Context): FunnyJokeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FunnyJokeDatabase::class.java,
                    "funny_joke_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

