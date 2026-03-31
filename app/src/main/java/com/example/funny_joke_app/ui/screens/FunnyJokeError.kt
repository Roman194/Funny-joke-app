package com.example.funny_joke_app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.funny_joke_app.ui.components.FunnyJokeTopField
import com.example.funny_joke_app.ui.FunnyJokeAction

@Composable
fun FunnyJokeError(
    errorResponse: ErrorResponse,
    onAction: (FunnyJokeAction) -> Unit
) {
    Column {
        FunnyJokeTopField(
            isError = true,
            isLoading = false,
            onAction = onAction
        )

        Text(
            text = errorResponse.errorMessage,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 1f),
            modifier = Modifier.padding(16.dp)
        )
    }
}