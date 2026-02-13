package com.example.funny_joke_app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.funny_joke_app.data.Either.Either
import com.example.funny_joke_app.data.FunnyJokeRepository
import com.example.funny_joke_app.models.FunnyJokeEntity
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.models.ToEntity
import com.example.funny_joke_app.models.ToUI
import com.example.funny_joke_app.models.toStringType
import kotlinx.coroutines.launch

class FunnyJokeViewModel(val repository: FunnyJokeRepository): ViewModel(){

    var funnyJokeUiState: FunnyJokeUiState by mutableStateOf(FunnyJokeUiState.Start)


    fun onAction(action: FunnyJokeAction){
        when(action){
            is FunnyJokeAction.GetNewJoke -> getNewJoke()
            is FunnyJokeAction.GetSavedJoke -> getSavedJoke()
            is FunnyJokeAction.OnSaveJoke -> saveCurrentJoke(currentJoke = action.currentJoke)
        }
    }


    fun getNewJoke(){

        viewModelScope.launch {
            funnyJokeUiState = FunnyJokeUiState.Loading(isLoading = true)

            val response = repository.GetNewJoke()

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.toStringType()
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = response.value.ToUI()
                    )
            }
        }
    }

    fun getSavedJoke(){

        viewModelScope.launch {
            funnyJokeUiState = FunnyJokeUiState.Loading(isLoading = true)

            val response = repository.GetSavedJoke()

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.toStringType()
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = response.value.ToUI()
                    )
            }
        }
    }

    fun saveCurrentJoke(currentJoke: FunnyJokeUI){

        viewModelScope.launch {
            funnyJokeUiState = FunnyJokeUiState.Loading(isLoading = true)

            val response = repository.SaveJoke(funnyJokeEntity = currentJoke.ToEntity())

            funnyJokeUiState = when(response){
                is Either.Fail ->
                    FunnyJokeUiState.Error(
                        errorMessage = response.value.toStringType()
                    )

                is Either.Success ->
                    FunnyJokeUiState.Success(
                        funnyJoke = response.value.ToUI()
                    )
            }
        }
    }
}