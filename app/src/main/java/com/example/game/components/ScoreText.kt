package com.example.game.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
@Composable
fun scoreText(score: Int){
    Text(
        text = "Счёт: $score",
        color = Color.Yellow,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    )
}
@Composable
fun scoreTextEnd(score: Int) {
    Text(
        text = "Счёт $score",
        color = Color.Yellow,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    )
}