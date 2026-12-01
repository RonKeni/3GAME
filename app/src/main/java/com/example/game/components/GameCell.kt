package com.example.game.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.game.R
import com.example.game.ui.theme.CellType

@Composable
fun GameCell(
    type: CellType,
    isSelected: Boolean = false,
    isMatched: Boolean = false,
    onClick: () -> Unit
) {
    val yOffset = animateCellOffset(isSelected)

    val animation = CellAnimation(
        isSelected = isSelected,
        isMatched = isMatched

    )

    val icon = when (type) {
        CellType.STAR -> R.drawable.star
        CellType.SPUTNIK -> R.drawable.sputnik
        CellType.RACETA -> R.drawable.raceta
        CellType.LUNA -> R.drawable.luna
        CellType.EMPTY -> null
    }

    Box(
        modifier = Modifier
            .padding(2.dp)
            .offset {
                IntOffset(
                    x = 0,
                    y = yOffset.toInt()
                )
            }
            .graphicsLayer {
                scaleX = animation.scale
                scaleY = animation.scale
            }
            .aspectRatio(1f)
            .border(
                width = animation.borderWidth,
                color = Color.Yellow,
                shape = RoundedCornerShape(4.dp)
            )
            .background(
                color = Color(0x553A5D7A),
                shape = RoundedCornerShape(4.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        icon?.let {
            Image(
                painter = painterResource(id = it),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(0.8f)
            )
        }
    }
}

