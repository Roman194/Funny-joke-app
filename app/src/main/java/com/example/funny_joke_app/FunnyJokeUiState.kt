package com.example.funny_joke_app

import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.data.ErrorResponse

sealed interface FunnyJokeUiState {
    object Loading : FunnyJokeUiState
    
    data class Success(
        val joke: FunnyJokeUI,
        val imageUrl: String
    ) : FunnyJokeUiState
    
    data class Error(
        val errorResponse: ErrorResponse
    ) : FunnyJokeUiState