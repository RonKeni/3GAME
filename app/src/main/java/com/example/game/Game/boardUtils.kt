package com.example.game.Game

import com.example.game.ui.theme.CellType

fun removeMatches(
board: MutableList<CellType>,
matches: Set<Int>
) {
    matches.forEach { index ->
        board[index] = CellType.EMPTY
    }
}

fun dropCells(
    board: MutableList<CellType>
) {

    val columns = BOARD_SIZE
    val rows = BOARD_SIZE

    for (col in 0 until columns) {

        val values = mutableListOf<CellType>()

        for (row in rows - 1 downTo 0) {

            val index = row * columns + col

            if (board[index] != CellType.EMPTY) {
                values.add(board[index])
            }
        }

        for (row in rows - 1 downTo 0) {

            val index = row * columns + col

            board[index] =
                if (values.isNotEmpty()) {
                    values.removeAt(0)
                } else {
                    CellType.EMPTY
                }
        }
    }
}

fun fillEmptyCells(
    board: MutableList<CellType>
) {

    val gamePieces = CellType.entries.filter {
        it != CellType.EMPTY
    }

    board.indices.forEach { index ->

        if (board[index] == CellType.EMPTY) {
            board[index] = gamePieces.random()
        }
    }
}