package com.example.game.Game


import com.example.game.ui.theme.CellType
import kotlin.math.abs

fun isNeighbor(
    first: Int,
    second: Int
): Boolean {

    val row1 = first / BOARD_SIZE
    val col1 = first % BOARD_SIZE

    val row2 = second / BOARD_SIZE
    val col2 = second % BOARD_SIZE

    return abs(row1 - row2) +
            abs(col1 - col2) == 1
}

fun swap(
    board: MutableList<CellType>,
    first: Int,
    second: Int
) {
    val temp = board[first]
    board[first] = board[second]
    board[second] = temp
}