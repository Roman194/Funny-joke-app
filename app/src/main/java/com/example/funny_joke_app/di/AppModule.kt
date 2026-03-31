package com.example.funny_joke_app.di

import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.data.FunnyJokeRepositoryImpl
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.NetworkDataSource
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.example.funny_joke_app.data.storage.StorageDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

@Module
@InstallIn(ViewModelComponent::class)
class AppModule {
    @Provides
    @ViewModelScoped
    fun provideHumorApiService(): HumorApiService {
        return Retrofit.Builder()
            .baseUrl("https://api.humorapi.com/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(HumorApiService::class.java)
    }

    @Provides
    @ViewModelScoped
    fun provideDuckApiService(): DuckApiService {
        return Retrofit.Builder()
            .baseUrl("https://random-d.uk/api/")
            .build()
            .create(DuckApiService::class.java)
    }

    @Provides
    @ViewModelScoped
    fun provideNetworkDataSource(
        humorApiService: HumorApiService,
        duckApiService: DuckApiService
    ): NetworkDataSource {
        return NetworkDataSource(humorApiService, duckApiService)
    }

    @Provides
    @ViewModelScoped
    fun provideStorageDataSource(jokeDao: FunnyJokeDao): StorageDataSource {
        return StorageDataSource(jokeDao)
    }

    @Provides
    @ViewModelScoped
    fun provideFunnyJokeRepository(
        networkDataSource: NetworkDataSource,
        storageDataSource: StorageDataSource
    ): FunnyJokeRepository {
        return FunnyJokeRepositoryImpl(networkDataSource, storageDataSource)
    }
}