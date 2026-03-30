package com.example.funny_joke_app

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.funny_joke_app.ui.FunnyJokeScreen
import com.example.funny_joke_app.ui.FunnyJokeViewModel
import com.example.funny_joke_app.ui.theme.Funny_Joke_AppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: FunnyJokeViewModel = hiltViewModel()
            Funny_Joke_AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    FunnyJokeScreen(
                        funnyJokeUiState = viewModel.funnyJokeUiState,
                        onAction = {
                            viewModel.onAction(it)
                        }
                    )
                }
            }
        }
    }
}