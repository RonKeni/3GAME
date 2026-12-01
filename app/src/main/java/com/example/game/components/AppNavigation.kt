package com.example.game.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.game.Screen.GameScreen
import com.example.game.Screen.mainMenu
import com.example.game.Screen.resultatScreen
import com.example.game.Screen.StartScreen
import com.example.game.Screen.LeaderboardScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    var finalScore by remember {
        mutableIntStateOf(0)
    }

    var playerName by remember {
        mutableStateOf("Player")
    }

    NavHost(
        navController = navController,
        startDestination = "start"
    ) {

        composable("start") {
            StartScreen(
                onStart = { name ->
                    playerName = name
                    navController.navigate("menu") {
                        popUpTo("start") { inclusive = true }
                    }
                }
            )
        }

        composable("menu") {
            mainMenu(
                navController = navController,
                onPlayClick = {
                    navController.navigate("game")
                }
            )
        }

        composable("game") {
            GameScreen(
                onTimeFinished = { resultScore ->
                    finalScore = resultScore
                    navController.navigate("resultat")
                }
            )
        }

        composable("resultat") {
            resultatScreen(
                score = finalScore,
                playerName = playerName,
                navController = navController,
                onPlayClick = {
                    navController.navigate("game") {
                        popUpTo("game") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("records") {
            LeaderboardScreen(
                playerName = playerName,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}