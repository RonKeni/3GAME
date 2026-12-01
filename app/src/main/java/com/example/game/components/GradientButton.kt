package com.example.game.components

import android.R
import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun gradientButton(text: String,
                   onClick: () -> Unit){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .width(200.dp)
            .height(48.dp)
            .background(
                brush = Brush.horizontalGradient(
                    listOf(
                        Color(0xFFC411DF),
                        Color(0xFF37E4EA)
                    )
                ),
                shape = RoundedCornerShape(50)
            )

    ){
        Text(
        text =text,
            color = Color.White
        )

    }
}