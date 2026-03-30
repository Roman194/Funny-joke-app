package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HumorJokeResponse(
    @Json(name = "id")
    val id: Int,
    @Json(name = "joke")
    val joke: String,
    @Json(name = "category")
    val category: String? = null
)
