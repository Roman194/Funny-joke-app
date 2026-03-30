package com.example.funny_joke_app.di

import android.content.Context
import androidx.room.Room
import com.example.funny_joke_app.data.storage.FunnyJokeDatabase
import com.example.funny_joke_app.data.storage.SavedJokesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object StorageModule {

    private const val DATABASE_NAME = "funny_joke_database"

    @Provides
    @Singleton
    fun provideFunnyJokeDatabase(
        @ApplicationContext context: Context
    ): FunnyJokeDatabase {
        return Room.databaseBuilder(
            context,
            FunnyJokeDatabase::class.java,
            DATABASE_NAME
        ).fallbackToDestructiveMigration(true)
            .build()
    }

    @Provides
    @Singleton
    fun provideSavedJokesDao(
        database: FunnyJokeDatabase
    ): SavedJokesDao {
        return database.savedJokesDao()
    }
}
