package com.exel8.chessalarm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import com.exel8.chessalarm.ui.screen.AlarmActiveScreen
import com.exel8.chessalarm.ui.screen.AlarmListScreen
import com.exel8.chessalarm.ui.theme.ChessAlarmTheme

sealed class Screen {
    object AlarmList : Screen()
    data class AlarmActive(val alarmId: Long = 0L) : Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChessAlarmTheme {
                var screen by remember { mutableStateOf<Screen>(Screen.AlarmList) }

                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (val s = screen) {
                        is Screen.AlarmList -> {
                            AlarmListScreen(
                                onCreateAlarm = {
                                    // TODO: open create alarm flow later
                                },
                                onOpenAlarm = { id -> screen = Screen.AlarmActive(alarmId = id) }
                            )
                        }
                        is Screen.AlarmActive -> {
                            AlarmActiveScreen(
                                alarmId = s.alarmId,
                                onStopAttempt = {
                                    // We'll implement puzzle enforcement later
                                },
                                onBackToList = { screen = Screen.AlarmList }
                            )
                        }
                    }
                }
            }
        }
    }
}
