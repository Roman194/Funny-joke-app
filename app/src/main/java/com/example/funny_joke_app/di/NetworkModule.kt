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

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private fun buildRetrofit(baseUrl: String) = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .addCallAdapterFactory(EitherCallAdapterFactory())
        .build()

    @Provides
    @Singleton
    @Named("humor")
    fun provideHumorRetrofit(): Retrofit = buildRetrofit("https://api.humorapi.com/")

    @Provides
    @Singleton
    @Named("duck")
    fun provideDuckRetrofit(): Retrofit = buildRetrofit("https://random-d.uk/api/")

    @Provides
    @Singleton
    fun provideHumorApiService(@Named("humor") retrofit: Retrofit): HumorApiService =
        retrofit.create(HumorApiService::class.java)

    @Provides
    @Singleton
    fun provideDuckApiService(@Named("duck") retrofit: Retrofit): DuckApiService =
        retrofit.create(DuckApiService::class.java)
}
