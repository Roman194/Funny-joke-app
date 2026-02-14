package com.example.funny_joke_app.data.storage

import android.content.Context
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JokeStorage @Inject constructor(
    private val context: Context,
    private val gson: Gson
) {
    private val sharedPrefs = context.getSharedPreferences("funny_jokes_storage", Context.MODE_PRIVATE)
    private val jokesKey = "saved_jokes"

    suspend fun insertJoke(joke: FunnyJokeEntity): Long {
        val jokes = getAllJokes().toMutableList()
        val newId = if (jokes.isEmpty()) 1 else (jokes.maxOf { it.id } + 1)
        val newJoke = joke.copy(id = newId)
        jokes.add(newJoke)
        saveJokes(jokes)
        return newId.toLong()
    }

    suspend fun getRandomJoke(): FunnyJokeEntity? {
        val jokes = getAllJokes()
        return if (jokes.isNotEmpty()) {
            jokes.random()
        } else {
            null
        }
    }

    suspend fun getJokesCount(): Int {
        return getAllJokes().size
    }

    private fun getAllJokes(): List<FunnyJokeEntity> {
        val json = sharedPrefs.getString(jokesKey, null) ?: return emptyList()
        val type = object : TypeToken<List<FunnyJokeEntity>>() {}.type
        return gson.fromJson(json, type)
    }

    private fun saveJokes(jokes: List<FunnyJokeEntity>) {
        val json = gson.toJson(jokes)
        sharedPrefs.edit().putString(jokesKey, json).apply()
    }
}
