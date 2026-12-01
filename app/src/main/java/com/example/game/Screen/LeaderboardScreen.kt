package com.example.game.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.ui.theme.ApiClient
import com.example.game.ui.theme.GameResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun formatDate(timestamp: Long?): String {
    if (timestamp == null) return "—"
    val format = SimpleDateFormat("dd.MM.yy HH:mm", Locale.getDefault())
    return format.format(Date(timestamp * 1000))
}

@Composable
private fun ResultRow(
    place: String,
    name: String,
    score: String,
    date: String,
    color: Color = Color.White,
    weight: FontWeight = FontWeight.Normal
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(place, color = color, fontWeight = weight, fontSize = 16.sp, modifier = Modifier.weight(0.6f))
        Text(
            name, color = color, fontWeight = weight, fontSize = 16.sp,
            maxLines = 1, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1.9f)
        )
        Text(score, color = color, fontWeight = weight, fontSize = 16.sp, modifier = Modifier.weight(1f))
        Text(date, color = color, fontWeight = weight, fontSize = 14.sp, modifier = Modifier.weight(1.8f))
    }
}

@Composable
fun LeaderboardScreen(playerName: String, onBack: () -> Unit) {
    var results by remember { mutableStateOf<List<GameResult>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            val response = ApiClient.getResults(playerName)
            if (response.errorMsg.isNullOrEmpty()) {
                results = response.results.sortedByDescending { it.result }
            } else {
                errorMsg = response.errorMsg
            }
        } catch (e: Exception) {
            errorMsg = "Не удалось загрузить рекорды. Проверьте интернет."
            println("DEBUG NETWORK ERROR: ${e.message}")
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E1433))
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Таблица лидеров", color = Color.White, fontSize = 28.sp)
        Spacer(modifier = Modifier.height(16.dp))

        ResultRow(
            place = "№",
            name = "Имя",
            score = "Очки",
            date = "Дата",
            color = Color(0xFF8E97B5),
            weight = FontWeight.Bold
        )

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else if (errorMsg != null) {
                Text(errorMsg!!, color = Color.Yellow, fontSize = 18.sp)
            } else if (results.isEmpty()) {
                Text("Пока нет рекордов", color = Color.White, fontSize = 20.sp)
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    itemsIndexed(results) { index, result ->
                        ResultRow(
                            place = "${index + 1}",
                            name = result.userName ?: playerName,
                            score = "${result.result}",
                            date = formatDate(result.dateTime)
                        )
                    }
                }
            }
        }

        Button(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) {
            Text("Назад в игру")
        }
    }
}