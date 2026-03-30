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

private const val HUMOR_BASE_URL = "https://api.humorapi.com/"
private const val DUCK_BASE_URL = "https://random-d.uk/api/"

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
    @Named("HumorRetrofit")
    fun provideHumorRetrofit(moshi: Moshi): Retrofit =
        Retrofit.Builder()
            .baseUrl(HUMOR_BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

    @Provides
    @Singleton
    @Named("DuckRetrofit")
    fun provideDuckRetrofit(moshi: Moshi): Retrofit =
        Retrofit.Builder()
            .baseUrl(DUCK_BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

    @Provides
    @Singleton
    fun provideHumorApiService(
        @Named("HumorRetrofit") retrofit: Retrofit
    ): HumorApiService = retrofit.create(HumorApiService::class.java)

    @Provides
    @Singleton
    fun provideDuckApiService(
        @Named("DuckRetrofit") retrofit: Retrofit
    ): DuckApiService = retrofit.create(DuckApiService::class.java)
}
