package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HumorApiResponse(
    @Json(name = "joke")
    val joke: String? = null,

    @Json(name = "setup")
    val setup: String? = null,

    @Json(name = "delivery")
    val delivery: String? = null
)
