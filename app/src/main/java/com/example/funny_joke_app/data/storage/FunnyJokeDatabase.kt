package com.example.funny_joke_app.data.storage

import android.content.Context
import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FunnyJokeDatabase @Inject constructor(
    private val jokeStorage: JokeStorage
) {
    suspend fun insertJoke(joke: FunnyJokeEntity): Long {
        return jokeStorage.insertJoke(joke)
    }

    suspend fun getRandomJoke(): FunnyJokeEntity? {
        return jokeStorage.getRandomJoke()
    }

    suspend fun getJokesCount(): Int {
        return jokeStorage.getJokesCount()
    }
}
