package com.example.funny_joke_app.data.storage

import android.content.Context
import androidx.room.Room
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
    fun provideDatabase(@ApplicationContext context: Context): FunnyJokeDatabase =
        Room.databaseBuilder(context, FunnyJokeDatabase::class.java, "funny_jokes.db").build()

    @Provides
    fun provideFunnyJokeDao(db: FunnyJokeDatabase): FunnyJokeDao = db.funnyJokeDao()
}
