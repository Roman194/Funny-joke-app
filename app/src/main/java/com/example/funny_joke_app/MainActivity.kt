package com.example.funny_joke_app

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.hilt.navigation.compose.hiltViewModel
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
            Funny_Joke_AppTheme {

                val funnyJokeViewModel: FunnyJokeViewModel = hiltViewModel()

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
}//BuildConfig.HUMOR_API_KEY
//https://random-d.uk/api/randomimg