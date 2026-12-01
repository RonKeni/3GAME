package com.example.game.Game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

@Composable
fun gameTimer(
    startTime: Int = 60,
    onTimeFinished: () -> Unit
): Int {

    var timeLeft by remember {
        mutableIntStateOf(startTime)
    }

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }

        onTimeFinished()
    }

    return timeLeft
}