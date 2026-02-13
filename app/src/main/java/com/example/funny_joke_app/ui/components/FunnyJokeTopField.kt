package com.example.funny_joke_app.ui.components

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.example.funny_joke_app.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import com.example.funny_joke_app.ui.FunnyJokeAction

@Composable
fun FunnyJokeTopField(isError: Boolean, isLoading: Boolean, onAction: (FunnyJokeAction) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 16.dp,
                top = 32.dp,
                end = 16.dp
            ),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Funny jokes app",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(
                top = 32.dp,
                bottom = 16.dp
            ),
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Image(
                painter = painterResource(id=
                    if(!isError) R.drawable.smile_image_icon
                    else R.drawable.sad_image_icon
                ),
                contentDescription = "smile image",
                modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        ){
            Button(
                onClick = { onAction(FunnyJokeAction.GetSavedJoke) },
                enabled = !isLoading
            ) {
                Text(
                    text = "Get a saved joke",
                    textAlign = TextAlign.Center,
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier=Modifier.width(8.dp))

            Button(
                onClick = { onAction(FunnyJokeAction.GetNewJoke) },
                enabled = !isLoading
            ) {
                Text(
                    text = "Get a new joke",
                    textAlign = TextAlign.Center,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

        }
    }
}
