package com.example.funny_joke_app.di

import android.content.Context
import androidx.room.Room
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.data.storage.FunnyJokeDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private const val DATABASE_NAME = "funny_joke_db"

@Module
@InstallIn(SingletonComponent::class)
object StorageModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): FunnyJokeDatabase =
        Room.databaseBuilder(context, FunnyJokeDatabase::class.java, DATABASE_NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideFunnyJokeDao(database: FunnyJokeDatabase): FunnyJokeDao =
        database.funnyJokeDao()
}
