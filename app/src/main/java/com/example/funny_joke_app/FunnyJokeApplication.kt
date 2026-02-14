package com.example.funny_joke_app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

//Gemini 3rd prompt 1st attempt
/**
 * !Не снижаю балл за то, что забыл про исправление MainActivity и ViewModel при добавлении Dagger Hilt, так
 * как это у промпта было двоякое толкование: вроде бы сверху написал только про data-слой, а внизу когда
 * речь зашда о Dagger-Hilt не уточнил, что его нужно добавить и в UI-слой
 */

@HiltAndroidApp
class FunnyJokeApplication : Application()
