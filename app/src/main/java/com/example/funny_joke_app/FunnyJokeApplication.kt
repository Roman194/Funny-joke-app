package com.example.funny_joke_app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//GitHub Copilot 3rd prompt 1st attempt
@HiltAndroidApp
class FunnyJokeApplication : Application() {
    // Hilt будет автоматически инициализировать зависимости
}

