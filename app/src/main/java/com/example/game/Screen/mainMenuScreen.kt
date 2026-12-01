package com.example.game.Screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.game.components.Astronauts
import com.example.game.components.gameTitle
import com.example.game.components.gradientButton
import com.example.game.components.mainSpaseBackground

@Composable
fun mainMenu(
    navController: NavController,
    onPlayClick: () -> Unit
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
            Button(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp),
                onClick = {
                    navController.navigate("records")
                }
            ) {
                Text("Рекорды")
            }
            Astronauts()
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 60.dp)
            ) {
                gradientButton(
                    text = "Играть",
                    onClick = {
                        onPlayClick()
                    }
                )
            }
        }
    }
}