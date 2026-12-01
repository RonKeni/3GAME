package com.example.game.Screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.Game.BOARD_SIZE
import com.example.game.Game.dropCells
import com.example.game.Game.fillEmptyCells
import com.example.game.Game.findMatches
import com.example.game.Game.isNeighbor
import com.example.game.Game.removeMatches
import com.example.game.Game.swap

import com.example.game.components.AstronautsAtack
import com.example.game.components.GameCell
import com.example.game.components.gameSpaseBackground
import com.example.game.components.gameTitle
import com.example.game.components.scoreText
import com.example.game.ui.theme.CellType
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    onTimeFinished: (Int) -> Unit
) {

    val board = remember {
        mutableStateListOf<CellType>().apply {
            repeat(BOARD_SIZE * BOARD_SIZE) {
                add(
                    CellType.entries
                        .filter { it != CellType.EMPTY }
                        .random()
                )
            }
        }
    }

    var selectedIndex by remember {
        mutableStateOf<Int?>(null)
    }

    var score by remember {
        mutableIntStateOf(0)
    }
    var timeLeft by remember {
        mutableIntStateOf(10)
    }
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }

        onTimeFinished(score)
    }

    gameSpaseBackground {
Box(
    modifier = Modifier.fillMaxSize()
){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            gameTitle()

            Spacer(
                modifier = Modifier.height(16.dp)
            )
            Text(
                text = "Время: $timeLeft",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            scoreText(
                score = score
            )

            Spacer(
                modifier = Modifier.height(160.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(BOARD_SIZE),
                modifier = Modifier.fillMaxWidth(0.95f)
                    .aspectRatio(1f),

                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                items(board.size) { index ->

                    GameCell(
                        type = board[index],
                        isSelected = selectedIndex == index,
                        onClick = {

                            if (selectedIndex == null) {

                                selectedIndex = index

                            } else {

                                val first = selectedIndex!!

                                if (
                                    isNeighbor(
                                        first,
                                        index
                                    )
                                ) {

                                    swap(
                                        board,
                                        first,
                                        index
                                    )

                                    val matches =
                                        findMatches(board)

                                    if (matches.isNotEmpty()) {

                                        score += matches.size * 10

                                        removeMatches(
                                            board,
                                            matches
                                        )

                                        dropCells(board)

                                        fillEmptyCells(board)

                                    } else {

                                        swap(
                                            board,
                                            first,
                                            index
                                        )
                                    }
                                }

                                selectedIndex = null
                            }
                        }
                    )
                }
            }
            }
    AstronautsAtack()
        }
    }
}