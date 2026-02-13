package com.example.funny_joke_app.ui

import com.example.funny_joke_app.models.FunnyJokeUI

interface FunnyJokeUiState {
    object Start: FunnyJokeUiState
    object Loading: FunnyJokeUiState
    data class Success (val funnyJoke: FunnyJokeUI): FunnyJokeUiState
    data class Error(val errorMessage: String): FunnyJokeUiState

}