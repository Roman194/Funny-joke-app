package com.example.funny_joke_app.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel
import com.example.funny_joke_app.data.FunnyJokeRepository

class FunnyJokeViewModelFactory(
    private val repository: FunnyJokeRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FunnyJokeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FunnyJokeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

