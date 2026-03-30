package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DuckImageResponse(
    @Json(name = "url")
    val url: String,
    @Json(name = "message")
    val message: String? = null,
    @Json(name = "status")
    val status: Int? = null
)
