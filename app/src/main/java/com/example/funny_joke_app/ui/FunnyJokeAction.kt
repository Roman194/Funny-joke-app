package com.example.funny_joke_app.ui

import com.example.funny_joke_app.models.FunnyJokeUI

sealed interface FunnyJokeAction {
    data class OnSaveJoke(val currentJoke: FunnyJokeUI): FunnyJokeAction
    object GetNewJoke: FunnyJokeAction
    object GetSavedJoke: FunnyJokeAction
}