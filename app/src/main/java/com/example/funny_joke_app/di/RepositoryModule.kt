package com.example.funny_joke_app.di

import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.data.FunnyJokeRepositoryImpl
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFunnyJokeRepository(
        humorApiService: HumorApiService,
        duckApiService: DuckApiService,
        funnyJokeDao: FunnyJokeDao
    ): FunnyJokeRepository {
        return FunnyJokeRepositoryImpl(humorApiService, duckApiService, funnyJokeDao)
    }
}
