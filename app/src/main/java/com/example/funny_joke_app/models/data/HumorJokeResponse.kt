package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json

data class HumorJokeResponse(
    @Json(name = "joke")
    val joke: String,
    @Json(name = "id")
    val id: Int? = null,
    @Json(name = "type")
    val type: String? = null
)

