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

//Koda 3rd prompt 2nd attempt
/**
 * Я откатил build.gradle файл до начального состояния. Вижу что у тебя возникли проблемы с RoomDB,
 * однако все нужные для его работы зависимости уже были предварительно добавлены. Проблема была
 * где-то в сгенерированном коде.
 *
 * По заданию требуется использовать Room как локальное хранилище, а для десереализации данных (если
 * это требуется) - использовать Moshi. Перепиши решение на использование этих библиотек.
 *
 * Также учитывая, что у тебя в прошлый раз начались проблемы именно после попыток подключить
 * зависимости, теперь я запрещаю тебе редактировать Gradle-файлы зависимостей. Если считаешь, что
 * чего-то в них не хватает, то выведи мне эти зависимости в чат, но при прочих равных чтобы добиться
 * успешной сборки лучше изменить сгенерированный код, чем предлагать добавить новые зависимости.
 *
 * Ещё прошу тебя не зацыкливаться на ошибках сборки. Если после двух ошибок тебе не удаётся найти
 * решение, то лучше просто опиши проблему мне и я попытаюсь её решить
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
