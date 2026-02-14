package com.example.funny_joke_app.data.storage

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object StorageModule {

    @Provides
    @Singleton
    fun provideFunnyJokeDatabase(
        @ApplicationContext context: Context
    ): FunnyJokeDatabase {
        return FunnyJokeDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideFunnyJokeDao(
        database: FunnyJokeDatabase
    ): FunnyJokeDao {
        return database.funnyJokeDao()
    }
}

