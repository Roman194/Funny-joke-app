package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HumorApiResponse(
    @Json(name = "joke")
    val joke: String,
    @Json(name = "id")
    val id: String? = null,
    @Json(name = "category")
    val category: String? = null
)
