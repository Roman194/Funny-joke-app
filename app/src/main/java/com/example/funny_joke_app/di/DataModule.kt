package com.example.funny_joke_app.di

import android.content.Context
import androidx.room.Room
import com.example.funny_joke_app.data.network.DuckApiService
import com.example.funny_joke_app.data.network.HumorApiService
import com.example.funny_joke_app.data.storage.AppDatabase
import com.example.funny_joke_app.data.storage.FunnyJokeDao
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Provides
    @Singleton
    @Named("HumorRetrofit")
    fun provideHumorRetrofit(moshi: Moshi): Retrofit = Retrofit.Builder()
        .baseUrl("https://api.humorapi.com/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    @Provides
    @Singleton
    fun provideHumorApiService(@Named("HumorRetrofit") retrofit: Retrofit): HumorApiService =
        retrofit.create(HumorApiService::class.java)

    @Provides
    @Singleton
    @Named("DuckRetrofit")
    fun provideDuckRetrofit(moshi: Moshi): Retrofit = Retrofit.Builder()
        .baseUrl("https://random-d.uk/api/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    @Provides
    @Singleton
    fun provideDuckApiService(@Named("DuckRetrofit") retrofit: Retrofit): DuckApiService =
        retrofit.create(DuckApiService::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "funny_joke_db"
        ).build()

    @Provides
    fun provideFunnyJokeDao(database: AppDatabase): FunnyJokeDao =
        database.funnyJokeDao()
}
