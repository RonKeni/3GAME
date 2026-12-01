package com.example.game.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.example.game.components.gameTitle
import com.example.game.components.gradientButton
import com.example.game.components.mainSpaseBackground

@Composable
fun StartScreen(
    onStart: (String) -> Unit
) {
    var name by remember { mutableStateOf("Player") }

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
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Введите ваше имя",
                    color = androidx.compose.ui.graphics.Color.White,
                    fontSize = 24.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { if (it.length <= 15) name = it },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                    modifier = Modifier.fillMaxWidth(0.8f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                gradientButton(
                    text = "Начать",
                    onClick = {
                        if (name.isNotBlank()) {
                            onStart(name.trim())
                        }
                    }
                )
            }
        }
    }
}