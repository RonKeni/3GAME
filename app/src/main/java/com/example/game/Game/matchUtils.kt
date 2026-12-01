package com.example.game.Game

import com.example.game.ui.theme.CellType

fun findMatches(
    board: List<CellType>
): Set<Int> {

    val matches = mutableSetOf<Int>()
    val size = BOARD_SIZE

    // Горизонталь
    for (row in 0 until size) {
        for (col in 0 until size - 2) {

            val first = row * size + col
            val second = first + 1
            val third = first + 2

            if (
                board[first] == board[second] &&
                board[first] == board[third]
            ) {
                matches.add(first)
                matches.add(second)
                matches.add(third)
            }
        }
    }

    // Вертикаль
    for (col in 0 until size) {
        for (row in 0 until size - 2) {

            val first = row * size + col
            val second = first + size
            val third = first + size * 2

            if (
                board[first] == board[second] &&
                board[first] == board[third]
            ) {
                matches.add(first)
                matches.add(second)
                matches.add(third)
            }
        }
    }

    return matches
}