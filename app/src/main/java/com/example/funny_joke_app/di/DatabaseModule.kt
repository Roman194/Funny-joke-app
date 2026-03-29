package com.example.funny_joke_app.di

import android.content.Context
import androidx.room.Room
import com.example.funny_joke_app.data.storage.AppDatabase
import com.example.funny_joke_app.data.storage.FunnyJokeDao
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "funny_joke_db"
        ).build()
    }

    @Provides
    fun provideFunnyJokeDao(database: AppDatabase): FunnyJokeDao {
        return database.funnyJokeDao()
    }
}
