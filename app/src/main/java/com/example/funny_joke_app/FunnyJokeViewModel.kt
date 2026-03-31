package com.example.funny_joke_app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.models.data.Either
import com.example.funny_joke_app.models.data.ErrorResponse
import com.example.funny_joke_app.models.data.FunnyJokeUI
import com.example.funny_joke_app.ui.FunnyJokeAction
import com.example.funny_joke_app.ui.FunnyJokeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FunnyJokeViewModel @Inject constructor(
    private val repository: FunnyJokeRepository
) : ViewModel() {
    private val _funnyJokeUiState = MutableStateFlow(com.example.funny_joke_app.ui.FunnyJokeUiState())
    val funnyJokeUiState: StateFlow<FunnyJokeUiState> = _funnyJokeUiState

    fun onAction(action: FunnyJokeAction) {
        when (action) {
            is FunnyJokeAction.GetNewJoke -> {
                _funnyJokeUiState.value = _funnyJokeUiState.value.copy(isLoading = true)
                viewModelScope.launch {
                    val result = repository.getRandomJokeFromNetwork()
                    
                    _funnyJokeUiState.value = when (result) {
                        is Either.Right -> _funnyJokeUiState.value.copy(
                            isLoading = false,
                            joke = result.value.first,
                            imageUrl = result.value.second,
                            error = null
                        )
                        is Either.Left -> _funnyJokeUiState.value.copy(
                            isLoading = false,
                            joke = null,
                            imageUrl = null,
                            error = result.value
                        )
                    }
                }
            }
            is FunnyJokeAction.SaveJoke -> {
                val joke = _funnyJokeUiState.value.joke
                val imageUrl = _funnyJokeUiState.value.imageUrl
                
                if (joke != null && imageUrl != null) {
                    viewModelScope.launch {
                        repository.saveJokeToStorage(joke, imageUrl)
                    }
                }
            }
            is FunnyJokeAction.GetSavedJoke -> {
                _funnyJokeUiState.value = _funnyJokeUiState.value.copy(isLoading = true)
                viewModelScope.launch {
                    val result = repository.getRandomSavedJoke()
                    
                    _funnyJokeUiState.value = when (result) {
                        is Either.Right -> _funnyJokeUiState.value.copy(
                            isLoading = false,
                            joke = result.value.first,
                            imageUrl = result.value.second,
                            error = null
                        )
                        is Either.Left -> _funnyJokeUiState.value.copy(
                            isLoading = false,
                            joke = null,
                            imageUrl = null,
                            error = result.value
                        )
                    }
                }
            }
        }
    }
}