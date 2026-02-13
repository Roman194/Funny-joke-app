package com.example.funny_joke_app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.funny_joke_app.ui.FunnyJokeAction
import com.example.funny_joke_app.ui.components.FunnyJokeTopField

@Composable
fun FunnyJokeError(errorMessage: String, onAction: (FunnyJokeAction) -> Unit){
    Column {
        FunnyJokeTopField(
            isError = true,
            isLoading= false,
            onAction = onAction
        )

        Surface(
            color = MaterialTheme.colorScheme.error,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ){
            Text(
                text = errorMessage,
                color = androidx.compose.ui.graphics.Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }

    }
}