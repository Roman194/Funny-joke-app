package com.example.funny_joke_app.di

import android.content.Context
import androidx.room.Room
import com.example.funny_joke_app.data.storage.JokeDao
import com.example.funny_joke_app.data.storage.JokeDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): JokeDatabase =
        Room.databaseBuilder(
            context,
            JokeDatabase::class.java,
            "funny_joke_db"
        ).build()

    @Provides
    @Singleton
    fun provideJokeDao(database: JokeDatabase): JokeDao = database.jokeDao()
}
