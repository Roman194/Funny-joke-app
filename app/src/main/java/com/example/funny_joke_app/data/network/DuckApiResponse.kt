package com.example.funny_joke_app.data.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DuckApiResponse(
    @Json(name = "url") val url: String
)
