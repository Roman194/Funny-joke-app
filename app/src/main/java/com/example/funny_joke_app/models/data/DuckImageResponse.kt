package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json

data class DuckImageResponse(
    @field:Json(name = "url")
    val url: String
)

