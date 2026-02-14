package com.example.funny_joke_app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//GitHub Copilot 3rd prompt 3rd attempt
/**
 * Есть следующая проблема работы с Room:
 * Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the
 * version number. You can simply fix this by increasing the version number. Expected identity hash:
 * 1d4785a6fef7c42ba9c7fba12daae637, found: d39783490195dbc38cd5d009348b9e21
 */

@HiltAndroidApp
class FunnyJokeApplication : Application() {
    // Hilt будет автоматически инициализировать зависимости
}

