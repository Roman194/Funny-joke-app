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
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val HUMOR_API_BASE_URL = "https://api.humorapi.com/"
    private const val DUCK_API_BASE_URL = "https://random-d.uk/api/"

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    fun provideEitherCallAdapterFactory(): EitherCallAdapterFactory {
        return EitherCallAdapterFactory()
    }

    @Provides
    @Singleton
    @Named("HumorRetrofit")
    fun provideHumorRetrofit(
        moshi: Moshi,
        eitherCallAdapterFactory: EitherCallAdapterFactory
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(HUMOR_API_BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .addCallAdapterFactory(eitherCallAdapterFactory)
            .build()
    }

    @Provides
    @Singleton
    @Named("DuckRetrofit")
    fun provideDuckRetrofit(
        moshi: Moshi,
        eitherCallAdapterFactory: EitherCallAdapterFactory
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(DUCK_API_BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .addCallAdapterFactory(eitherCallAdapterFactory)
            .build()
    }

    @Provides
    @Singleton
    fun provideHumorApiService(
        @Named("HumorRetrofit") retrofit: Retrofit
    ): HumorApiService {
        return retrofit.create(HumorApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDuckApiService(
        @Named("DuckRetrofit") retrofit: Retrofit
    ): DuckApiService {
        return retrofit.create(DuckApiService::class.java)
    }
}
