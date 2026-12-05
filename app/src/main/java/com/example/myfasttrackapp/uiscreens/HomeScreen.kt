package com.example.myfasttrackapp.uiscreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.example.myfasttrackapp.MyBottomAppBar
import com.example.myfasttrackapp.R


@Composable
fun HomeScreen() {
    Box(modifier = Modifier.fillMaxSize().paint(
        painterResource(id = R.drawable.ft_background),
        contentScale = ContentScale.FillBounds)) {
        Column(modifier = Modifier.fillMaxSize()
            .align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Home", fontSize = 30.sp, color = Color.Blue)
        }
    }
    MyBottomAppBar()
}
