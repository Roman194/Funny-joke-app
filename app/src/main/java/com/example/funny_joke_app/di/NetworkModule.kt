package com.example.funny_joke_app.di

import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.RetrofitClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    
    @Provides
    @Singleton
    fun provideHumorApiService(): HumorApiService {
        return RetrofitClient.humorApiService
    }
    
    @Provides
    @Singleton
    fun provideDuckApiService(): DuckApiService {
        return RetrofitClient.duckApiService
    }
}