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
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.funny_joke_app.ui.FunnyJokeScreen
import com.example.funny_joke_app.ui.FunnyJokeViewModel
import com.example.funny_joke_app.ui.theme.Funny_Joke_AppTheme
import dagger.hilt.android.AndroidEntryPoint

//Koda 3rd prompt 3rd attempt
/**
 * Проблему решать не нужно, у меня все зависимости успешно подгрузились. А вот в сгенерированном
 * коде JokeStorage настроен на работу с Gson-либой, которой уже нет. Модифицируй данный файл или
 * убери его полностью, если он не нужен для работы с Room.
 *
 * Также в NetworkModule у тебя зачем-то прописан HttpLoggingInterceptor, хотя ты не добавлял
 * соответствующие зависимости. Давай просто уберём provideOkHttpClient и его использование ниже в
 * этом файле
 */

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
}
