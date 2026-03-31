package com.example.funny_joke_app

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.Either
import com.example.funny_joke_app.models.data.FunnyJokeUI
import com.example.funny_joke_app.ui.FunnyJokeAction
import com.example.funny_joke_app.ui.screens.FunnyJokeError
import com.example.funny_joke_app.ui.screens.FunnyJokeLoading
import com.example.funny_joke_app.ui.screens.FunnyJokeSuccess

@Composable
fun FunnyJokeApp(repository: FunnyJokeRepository) {
    val viewModel = FunnyJokeViewModel(repository)
    
    when {
        viewModel.funnyJokeUiState.value.isLoading -> {
            FunnyJokeLoading()
        }
        
        viewModel.funnyJokeUiState.value.error != null -> {
            val error = viewModel.funnyJokeUiState.value.error
            if (error is Either.Left<ErrorResponse> && error.value.errorNumber == 600) {
                FunnyJokeError(error = error.value)
            } else {
                FunnyJokeError(error = error?.value as? ErrorResponse)
            }
        }
        
        else -> {
            val joke = viewModel.funnyJokeUiState.value.joke
            val imageUrl = viewModel.funnyJokeUiState.value.imageUrl
            
            if (joke != null && imageUrl != null) {
                FunnyJokeSuccess(
                    joke = joke,
                    imageUrl = imageUrl,
                    onGetNewJoke = { viewModel.onAction(FunnyJokeAction.GetNewJoke) },
                    onSaveJoke = { viewModel.onAction(FunnyJokeAction.SaveJoke) },
                    onGetSavedJoke = { viewModel.onAction(FunnyJokeAction.GetSavedJoke) }
                )
            } else {
                Column {
                    Text(text = "No joke available")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.onAction(FunnyJokeAction.GetNewJoke) }) {
                        Text(text = "Get New Joke")
                    }
                }
            }
        }
    }
}