package com.example.funny_joke_app.di

import com.example.funny_joke_app.data.Either.EitherCallAdapterFactory
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Provides
    @Singleton
    fun provideHumorApiService(moshi: Moshi): HumorApiService {
        return Retrofit.Builder()
            .baseUrl("https://api.humorapi.com/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .addCallAdapterFactory(EitherCallAdapterFactory())
            .build()
            .create(HumorApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDuckApiService(moshi: Moshi): DuckApiService {
        return Retrofit.Builder()
            .baseUrl("https://random-d.uk/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .addCallAdapterFactory(EitherCallAdapterFactory())
            .build()
            .create(DuckApiService::class.java)
    }
}
