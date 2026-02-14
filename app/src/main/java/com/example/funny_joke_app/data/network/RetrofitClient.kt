package com.example.funny_joke_app.data.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitClient {
    private const val HUMOR_API_BASE_URL = "https://api.humorapi.com/"
    private const val DUCK_API_BASE_URL = "https://random-d.uk/api/"
    
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
    
    private val humorApiRetrofit = Retrofit.Builder()
        .baseUrl(HUMOR_API_BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    
    private val duckApiRetrofit = Retrofit.Builder()
        .baseUrl(DUCK_API_BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    
    val humorApiService: HumorApiService = humorApiRetrofit.create(HumorApiService::class.java)
    val duckApiService: DuckApiService = duckApiRetrofit.create(DuckApiService::class.java)
}