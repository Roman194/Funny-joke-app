package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json

/**
 * Response model for Humor API (https://api.humorapi.com/jokes/random)
 */
data class HumorJokeResponse(
    @Json(name = "id")
    val id: Int,
    @Json(name = "joke")
    val joke: String
)
