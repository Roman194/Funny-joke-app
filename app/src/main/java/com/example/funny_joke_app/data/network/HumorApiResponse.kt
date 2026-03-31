package com.example.funny_joke_app.data.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HumorApiResponse(
    @Json(name = "id") val id: Int,
    @Json(name = "joke") val joke: String
)
