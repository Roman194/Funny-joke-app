package com.example.funny_joke_app.di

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
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    @Named("humorRetrofit")
    fun provideHumorRetrofit(moshi: Moshi): Retrofit {
        return Retrofit.Builder()
            .baseUrl(HumorApiService.BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    @Singleton
    @Named("duckRetrofit")
    fun provideDuckRetrofit(moshi: Moshi): Retrofit {
        return Retrofit.Builder()
            .baseUrl(DuckApiService.BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    @Singleton
    fun provideHumorApiService(@Named("humorRetrofit") retrofit: Retrofit): HumorApiService {
        return retrofit.create(HumorApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDuckApiService(@Named("duckRetrofit") retrofit: Retrofit): DuckApiService {
        return retrofit.create(DuckApiService::class.java)
    }
}