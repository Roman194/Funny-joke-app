package com.example.funny_joke_app.di

import android.content.Context
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.data.FunnyJokeRepositoryImpl
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.network.RetrofitClient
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
object DataModule {

    @Singleton
    @Provides
    fun provideHumorApiService(): HumorApiService {
        return RetrofitClient.humorApiService
    }

    @Singleton
    @Provides
    fun provideDuckApiService(): DuckApiService {
        return RetrofitClient.duckApiService
    }

    @Singleton
    @Provides
    fun provideFunnyJokeDatabase(
        @ApplicationContext context: Context
    ): FunnyJokeDatabase {
        return FunnyJokeDatabase.getDatabase(context)
    }

    @Singleton
    @Provides
    fun provideFunnyJokeDao(database: FunnyJokeDatabase): FunnyJokeDao {
        return database.funnyJokeDao()
    }

    @Singleton
    @Provides
    fun provideFunnyJokeRepository(
        humorApiService: HumorApiService,
        duckApiService: DuckApiService,
        funnyJokeDao: FunnyJokeDao,
        @ApplicationContext context: Context
    ): FunnyJokeRepository {
        return FunnyJokeRepositoryImpl(
            humorApiService = humorApiService,
            duckApiService = duckApiService,
            funnyJokeDao = funnyJokeDao,
            context = context
        )
    }
}

