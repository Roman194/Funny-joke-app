package com.example.funny_joke_app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//GitHub Copilot 3rd prompt 1st attempt
/**
 * Хорошо, приложение запустилось! Но есть проблемы с получением данных из Joke API. Дело в том,
 * что в query нужно встраивать api-key, а не api_key.
 * Также я не очень понимаю зачем ты добавил в аргументы FunnyJokeRepositoryImpl context. Он не
 * используется, может быть его можно удалить?
 * Ещё перенеси пожалуйста все data-классы в отдельные файлы в папке models\data и рассмотри
 * FunnyJokeRoomEntity или FunnyJokeEntity и оставь в проекте только один из них. Не забудь
 * переписать код, зависящий от удаляемого data-класса на другой
 */

@HiltAndroidApp
class FunnyJokeApplication : Application() {
    // Hilt будет автоматически инициализировать зависимости
}

