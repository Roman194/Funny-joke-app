package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json

/**
 * Response model for Duck API (https://random-d.uk/api/random)
 */
data class DuckImageResponse(
    @Json(name = "url")
    val url: String,
    @Json(name = "message")
    val message: String
)
