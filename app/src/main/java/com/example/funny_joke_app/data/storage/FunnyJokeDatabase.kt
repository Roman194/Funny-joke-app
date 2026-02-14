package com.example.funny_joke_app.data.storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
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
        private const val DATABASE_NAME = "funny_jokes_database"

        @Volatile
        private var INSTANCE: FunnyJokeDatabase? = null

        fun getInstance(context: Context): FunnyJokeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FunnyJokeDatabase::class.java,
                    DATABASE_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}


