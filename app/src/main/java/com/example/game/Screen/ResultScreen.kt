package com.example.game.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.game.components.Astronauts
import com.example.game.components.gradientButton
import com.example.game.components.mainSpaseBackground
import com.example.game.ui.theme.ApiClient
import kotlinx.coroutines.launch

@Composable
fun resultatScreen(
    score: Int,
    playerName: String,
    navController: NavController,
    onPlayClick: () -> Unit
) {
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                ApiClient.sendResult(score, playerName)
            } catch (e: Exception) {
                println("ERROR SENDING RESULT: ${e.message}")
            }
        }
    }

    mainSpaseBackground {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = (-120).dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Время закончилось!",
                    color = Color.Yellow,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Счёт:",
                    color = Color.White,
                    fontSize = 28.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row {
                    Text(
                        text = score.toString(),
                        color = Color.Yellow,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "очков",
                        color = Color.White,
                        fontSize = 36.sp
                    )
                }
            }
            Astronauts()

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 60.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                gradientButton(
                    text = "заново",
                    onClick = {
                        onPlayClick()
                    }
                )
                Button(
                    onClick = {
                        navController.navigate("records") {
                            popUpTo("resultat") { inclusive = true }
                        }
                    }
                ) {
                    Text("Рекорды")
                }
            }
        }
    }
}