package com.example.funny_joke_app.data.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiClient @Inject constructor() {
    
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
    
    private val humorRetrofit = Retrofit.Builder()
        .baseUrl("https://api.humorapi.com/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    
    private val duckRetrofit = Retrofit.Builder()
        .baseUrl("https://random-d.uk/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    
    val humorApiService: HumorApiService = humorRetrofit.create(HumorApiService::class.java)
    val duckApiService: DuckApiService = duckRetrofit.create(DuckApiService::class.java)
}
