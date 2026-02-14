package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json

data class HumorJokeResponse(
    @field:Json(name = "joke")
    val joke: String,
    @field:Json(name = "id")
    val id: Int? = null,
    @field:Json(name = "type")
    val type: String? = null
)

