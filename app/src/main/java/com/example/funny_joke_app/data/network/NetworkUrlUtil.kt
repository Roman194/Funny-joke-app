package com.example.funny_joke_app.data.network

/**
 * Утилита для преобразования URL изображений утки с http на https
 */
object NetworkUrlUtil {
    fun convertDuckImageUrlToHttps(url: String): String {
        return if (url.startsWith("http://")) {
            url.replaceFirst("http://", "https://")
        } else {
            url
        }
    }
}

