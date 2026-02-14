package com.example.funny_joke_app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FunnyJokeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}