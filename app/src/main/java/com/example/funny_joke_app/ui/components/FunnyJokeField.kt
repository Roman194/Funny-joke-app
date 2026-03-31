package com.example.funny_joke_app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.funny_joke_app.R
import com.example.funny_joke_app.models.FunnyJokeUI
import com.example.funny_joke_app.ui.FunnyJokeAction

@Composable
fun FunnyJokeField(currentFunnyJoke: FunnyJokeUI, imageUrl: String, onAction: (FunnyJokeAction) -> Unit){

    val ctx = androidx.compose.ui.platform.LocalContext.current
    val imageLoader = coil.ImageLoader.Builder(ctx)
        .components {
            add(coil.decode.GifDecoder.Factory())
        }
        .build()
    val request = coil.request.ImageRequest.Builder(ctx)
        .data(imageUrl)
        .placeholder(R.drawable.duck_loading)
        .error(R.drawable.duck_load_error)
        .build()

    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .padding(
            start = 16.dp,
            end = 16.dp
        ),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        item{
            Text(
                text = currentFunnyJoke.jokeText,
                textAlign = TextAlign.Center,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item{
            AsyncImage(
                model = request,
                imageLoader = imageLoader,
                contentDescription = "Duck Photo",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
            )
        }

        item{
            Button(
                onClick = {
                    onAction(
                        FunnyJokeAction.OnSaveJoke(currentJoke = currentFunnyJoke.copy(duckImage = imageUrl))
                    ) },
                enabled = !currentFunnyJoke.isJokeFromStore
            ) {
                Text(
                    text = "Save it!",
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }

    }
}