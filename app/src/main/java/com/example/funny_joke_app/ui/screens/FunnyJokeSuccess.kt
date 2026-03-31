package com.example.funny_joke_app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.ui.FunnyJokeAction
import com.example.funny_joke_app.ui.components.FunnyJokeField
import com.example.funny_joke_app.ui.components.FunnyJokeTopField

@Composable
fun FunnyJokeSuccess(joke: Pair<FunnyJokeUI, String>, onAction: (FunnyJokeAction) -> Unit) {
    Column{
        FunnyJokeTopField(
            isError = false,
            isLoading= false,
            onAction = onAction
        )

        FunnyJokeField(
            currentFunnyJoke = joke.first,
            imageUrl = joke.second,
            onAction = onAction
        )
        FunnyJokeTopField(
            isError = false,
            isLoading= false,
            onAction = onAction
        )

        FunnyJokeField(
            currentFunnyJoke = currentJoke,
            onAction = onAction
        )
    }
}