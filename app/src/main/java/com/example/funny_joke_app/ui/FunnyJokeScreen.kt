package com.example.funny_joke_app.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.funny_joke_app.ui.components.FunnyJokeError
import com.example.funny_joke_app.ui.components.FunnyJokeLoading
import com.example.funny_joke_app.ui.components.FunnyJokeStart
import com.example.funny_joke_app.ui.components.FunnyJokeSuccess

@Composable
fun FunnyJokeScreen(modifier: Modifier = Modifier, funnyJokeUiState: FunnyJokeUiState){
    when(funnyJokeUiState) {
        FunnyJokeUiState.Start -> FunnyJokeStart()
        FunnyJokeUiState.Loading -> FunnyJokeLoading()
        is FunnyJokeUiState.Success -> FunnyJokeSuccess(
            currentJoke = funnyJokeUiState.currentJoke,
            currentDuckPhoto = funnyJokeUiState.currentDuckImage
        )
        is FunnyJokeUiState.Error -> FunnyJokeError(
            errorMessage = funnyJokeUiState.errorMessage
        )
    }
}