package com.example.funny_joke_app

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.funny_joke_app.ui.FunnyJokeScreen
import com.example.funny_joke_app.ui.FunnyJokeViewModel
import com.example.funny_joke_app.ui.theme.Funny_Joke_AppTheme
import kotlin.getValue
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.data.FunnyJokeRepositoryImpl
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val funnyJokeViewModel: FunnyJokeViewModel by viewModels()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Funny_Joke_AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    FunnyJokeScreen(
                        funnyJokeUiState = funnyJokeViewModel.funnyJokeUiState,
                        onAction = {
                            funnyJokeViewModel.onAction(it)
                        }
                    )
                }
            }
        }
    }
}