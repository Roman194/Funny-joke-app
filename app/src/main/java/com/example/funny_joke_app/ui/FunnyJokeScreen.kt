package com.example.funny_joke_app.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.funny_joke_app.ui.components.FunnyJokeTopField
import com.example.funny_joke_app.ui.screens.FunnyJokeError
import com.example.funny_joke_app.ui.screens.FunnyJokeLoading
import com.example.funny_joke_app.ui.screens.FunnyJokeSuccess

@Composable
fun FunnyJokeScreen(funnyJokeUiState: FunnyJokeUiState, onAction: (FunnyJokeAction) -> Unit) {
    when(funnyJokeUiState) {
        FunnyJokeUiState.Start -> FunnyJokeTopField(
            isError = false,
            isLoading = false,
            onAction = onAction
        )
        is FunnyJokeUiState.Loading -> FunnyJokeLoading()
        is FunnyJokeUiState.Success -> FunnyJokeSuccess(
            currentJoke = funnyJokeUiState.funnyJoke,
            onAction = onAction
        )
        is FunnyJokeUiState.Error -> FunnyJokeError(
            errorMessage = funnyJokeUiState.errorMessage,
            onAction = onAction
        )
    }
}