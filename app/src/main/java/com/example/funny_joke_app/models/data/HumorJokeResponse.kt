package com.example.funny_joke_app.models.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HumorJokeResponse(
    @Json(name = "joke")
    val joke: String = "",
    
    @Json(name = "error")
    val error: Boolean = false,
    
    @Json(name = "message")
    val message: String? = null,
    
    @Json(name = "code")
    val code: Int? = null
)
