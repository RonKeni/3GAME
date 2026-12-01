package com.example.game.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class CellAnimationState(
    val scale: Float,
    val borderWidth: Dp,
    val alpha: Float
)

@Composable
fun CellAnimation(
    isSelected: Boolean,
    isMatched: Boolean = false
): CellAnimationState {

    val scale by animateFloatAsState(
        targetValue = when {
            isMatched -> 0f
            isSelected -> 1.1f
            else -> 1f
        },
        animationSpec = tween(300),
        label = "cellScale"
    )

    val alpha by animateFloatAsState(
        targetValue = if (isMatched) 0f else 1f,
        animationSpec = tween(300),
        label = "cellAlpha"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isSelected) 3.dp else 0.dp,
        label = "cellBorder"
    )

    return CellAnimationState(
        scale = scale,
        borderWidth = borderWidth,
        alpha = alpha
    )
}

@Composable
fun animateCellOffset(
    isSelected: Boolean
): Float {

    return animateFloatAsState(
        targetValue = if (isSelected) -8f else 0f,
        animationSpec = tween(
            durationMillis = 250,
            easing = FastOutSlowInEasing
        ),
        label = "cellOffset"
    ).value
}