package com.example.funny_joke_app.di

import com.example.funny_joke_app.BuildConfig
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val HUMOR_API_BASE_URL = "https://api.humorapi.com/"
    private const val DUCK_API_BASE_URL = "https://random-d.uk/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("humorRetrofit")
    fun provideHumorRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(HUMOR_API_BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    @Named("duckRetrofit")
    fun provideDuckRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(DUCK_API_BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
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

    @Provides
    @Singleton
    fun provideHumorApiKey(): String {
        return BuildConfig.HUMOR_API_KEY
    }
}
