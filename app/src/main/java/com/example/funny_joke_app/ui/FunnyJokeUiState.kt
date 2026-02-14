package com.example.funny_joke_app.ui

import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse

interface FunnyJokeUiState {
    object Start: FunnyJokeUiState
    data class Loading (val isLoading: Boolean): FunnyJokeUiState
    data class Success (val funnyJoke: FunnyJokeUI): FunnyJokeUiState
    data class Error(val errorResponse: ErrorResponse): FunnyJokeUiState

}