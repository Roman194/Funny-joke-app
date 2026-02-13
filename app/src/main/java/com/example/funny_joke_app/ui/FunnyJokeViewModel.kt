package com.example.funny_joke_app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.ToEntity
import kotlinx.coroutines.launch

class FunnyJokeViewModel(val repository: FunnyJokeRepository): ViewModel(){

    var funnyJokeUiState: FunnyJokeUiState by mutableStateOf(FunnyJokeUiState.Start)
        private set

    fun getNewJoke(){
        funnyJokeUiState = FunnyJokeUiState.Loading

        viewModelScope.launch {

            val response = repository.GetNewJoke()

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.errorMessage
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = FunnyJokeUI(
                            jokeText = response.value.currentJoke,
                            duckImage = response.value.currentDuckImage,
                            isJokeFromStore = false
                        )
                    )
            }
        }
    }

    fun getSavedJoke(){
        funnyJokeUiState = FunnyJokeUiState.Loading

        viewModelScope.launch {

            val response = repository.GetSavedJoke()

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.errorMessage
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = FunnyJokeUI(
                            jokeText = response.value.joke_text,
                            duckImage = response.value.duck_image,
                            isJokeFromStore = true
                        )
                    )
            }
        }
    }

    fun saveCurrentJoke(currentJoke: FunnyJokeUI){
        funnyJokeUiState = FunnyJokeUiState.Loading

        viewModelScope.launch {

            val response = repository.SaveJoke(funnyJokeEntity = currentJoke.ToEntity())

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.errorMessage
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = FunnyJokeUI(
                            jokeText = response.value.joke_text,
                            duckImage = response.value.duck_image,
                            isJokeFromStore = true
                        )
                    )
            }
        }
    }
}