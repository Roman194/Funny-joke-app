package com.example.funny_joke_app.data.storage

import com.example.funny_joke_app.models.data.FunnyJokeEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FunnyJokeDao @Inject constructor(
    private val storage: JokeStorage
) {
    suspend fun insertJoke(joke: FunnyJokeEntity): Long {
        return storage.insertJoke(joke)
    }

    suspend fun getRandomJoke(): FunnyJokeEntity? {
        return storage.getRandomJoke()
    }

    suspend fun getJokesCount(): Int {
        return storage.getJokesCount()
    }
}
