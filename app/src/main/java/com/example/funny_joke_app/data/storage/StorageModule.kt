package com.example.funny_joke_app.data.storage

import android.content.Context
import com.google.gson.Gson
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
    fun provideGson(): Gson {
        return Gson()
    }

    @Provides
    @Singleton
    fun provideJokeStorage(
        @ApplicationContext context: Context,
        gson: Gson
    ): JokeStorage {
        return JokeStorage(context, gson)
    }

    @Provides
    @Singleton
    fun provideFunnyJokeDao(
        storage: JokeStorage
    ): FunnyJokeDao {
        return FunnyJokeDao(storage)
    }

    @Provides
    @Singleton
    fun provideFunnyJokeDatabase(
        jokeStorage: JokeStorage
    ): FunnyJokeDatabase {
        return FunnyJokeDatabase(jokeStorage)
    }
}
