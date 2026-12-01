package com.example.game.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.game.R

@Composable
fun Astronauts() {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(R.drawable.icgirl),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(y = (-100).dp)
                .size(120.dp)
        )

        Image(
            painter = painterResource(R.drawable.icboy),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(y = (-100).dp)
                .size(120.dp)
        )

    }
}
@Composable
fun AstronautsAtack(){
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(R.drawable.icgirlattack),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(y = 190.dp)
                .size(90.dp)
        )

        Image(
            painter = painterResource(R.drawable.icboyattack),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(y = 190.dp)
                .size(90.dp)
        )

    }
}