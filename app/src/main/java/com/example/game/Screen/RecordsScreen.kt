package com.example.game.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.components.gameTitle
import com.example.game.components.mainSpaseBackground

@Composable
fun recordsScreen(
    records: List<Int>,
    onBackClick: () -> Unit
) {
    mainSpaseBackground {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 80.dp)
            ) {
                gameTitle()
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Рекорды",
                    fontSize = 32.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(20.dp))

                records.sortedDescending().take(10).forEachIndexed { index, score ->
                    Text(

                        text = "${index + 1}. $score очков",
                        fontSize = 22.sp,
                        color = Color.White


                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onBackClick
                ) {
                    Text("Назад")
                }
            }
        }
    }
}