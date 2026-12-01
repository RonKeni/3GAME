package com.example.game.ui.theme

import kotlinx.serialization.Serializable

@Serializable
data class GameResult(
    val userName: String? = null,
   val result: Int = 0,
    val dateTime: Long? = null
)

@Serializable
data class ResultsResponse(
    val errorMsg: String? = null,
    val results: List<GameResult> = emptyList()
)