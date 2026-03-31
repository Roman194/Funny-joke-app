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

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FunnyJokeDatabase {
        return Room.databaseBuilder(
            context,
            FunnyJokeDatabase::class.java,
            "funny_joke_database"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideFunnyJokeDao(database: FunnyJokeDatabase): FunnyJokeDao {
        return database.funnyJokeDao()
    }
}