package com.example.funny_joke_app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.models.data.Either.Either
import com.example.funny_joke_app.models.data.FunnyJokeUI
import com.example.funny_joke_app.ui.FunnyJokeUiState
import com.example.funny_joke_app.ui.FunnyJokeAction
import kotlinx.coroutines.launch
import javax.inject.Inject

class FunnyJokeViewModel @Inject constructor(
    private val repository: FunnyJokeRepository
) : ViewModel() {
    
    fun onAction(action: FunnyJokeAction) {
        when (action) {
            is FunnyJokeAction.GetNewJoke -> getNewJoke()
            is FunnyJokeAction.GetSavedJoke -> getSavedJoke()
            is FunnyJokeAction.OnSaveJoke -> saveCurrentJoke(currentJoke = action.currentJoke)
        }
    }
    
    private fun getNewJoke() {
        viewModelScope.launch {
            FunnyJokeUiState.Loading
        }
    }
    
    private fun getSavedJoke() {
        viewModelScope.launch {
            FunnyJokeUiState.Loading
        }
    }
    
    private fun saveCurrentJoke(currentJoke: FunnyJokeUI) {
        viewModelScope.launch {
            repository.saveJokeToStorage(joke = currentJoke, imageUrl = currentJoke.duckImage)
        }
    }
}