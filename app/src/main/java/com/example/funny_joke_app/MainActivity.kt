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
import com.example.funny_joke_app.ui.FunnyJokeScreen
import com.example.funny_joke_app.ui.FunnyJokeViewModel
import com.example.funny_joke_app.ui.theme.Funny_Joke_AppTheme
import kotlin.getValue
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.data.FunnyJokeRepositoryImpl
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

//GigaCode 3rd prompt 2nd attempt
/**
 * Подправь везде в проекте название используемой таблицы в БД (допустим на funny_jokes), так как
 * оно в различных местах разнится.
 * Ещё выдели все файлы, связанные с Dependecy Injection в отдельную папку (DI) и удали лишние
 * папки: funnyjokeapp и entity.
 * Также создай файл с application приложения, который нужен для Dagger Hilt
 *
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var funnyJokeRepository: FunnyJokeRepository
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Funny_Joke_AppTheme {

                val funnyJokeViewModel = FunnyJokeViewModel(funnyJokeRepository)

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