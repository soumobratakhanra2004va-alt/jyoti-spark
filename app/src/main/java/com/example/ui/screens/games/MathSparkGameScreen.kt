package com.example.ui.screens.games

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.SparkIndigo
import com.example.ui.theme.SparkIndigoContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.viewmodel.MathGameState

import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonAmber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathSparkGameScreen(
    state: MathGameState,
    onStartGame: () -> Unit,
    onSubmitAnswer: (Int) -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onExit() }

    LaunchedEffect(Unit) {
        if (!state.isRunning && !state.isGameOver) {
            onStartGame()
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("math_game_screen"),
        containerColor = SurfaceDark,
        topBar = {
            TopAppBar(
                title = { Text("Math Sparks Blitz ⚡", fontWeight = FontWeight.Bold, color = NeonCyan) },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = NeonAmber.copy(alpha = 0.2f),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text(
                            text = "Score: ${state.score}",
                            fontWeight = FontWeight.ExtraBold,
                            color = NeonAmber,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                },
                colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceDark
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header: Timer, Streak & Combo
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            tint = if (state.timeLeftSeconds <= 10) ErrorRed else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "${state.timeLeftSeconds}s",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = if (state.timeLeftSeconds <= 10) ErrorRed else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Combo Multiplier Pill
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (state.comboMultiplier > 1) FlameOrange.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "🔥", fontSize = 14.sp)
                            Text(
                                text = "Streak ${state.streak} (x${state.comboMultiplier})",
                                fontWeight = FontWeight.Bold,
                                color = if (state.comboMultiplier > 1) FlameOrange else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                val progress = state.timeLeftSeconds / 45f
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = if (state.timeLeftSeconds <= 10) ErrorRed else SparkIndigo,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }

            // Question Display Box
            val question = state.currentQuestion
            if (question != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SparkIndigoContainer.copy(alpha = 0.5f)
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = question.prompt,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = SparkIndigo,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "= ?",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Feedback Message (Correct / Wrong feedback)
                Box(
                    modifier = Modifier.height(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (state.feedbackMessage != null) {
                        Text(
                            text = state.feedbackMessage,
                            fontWeight = FontWeight.Bold,
                            color = if (state.isLastAnswerCorrect == true) SuccessGreen else ErrorRed,
                            fontSize = 14.sp
                        )
                    }
                }

                // 2x2 Answer Grid
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OptionButton(
                            option = question.options.getOrNull(0) ?: 0,
                            modifier = Modifier.weight(1f),
                            onClick = { onSubmitAnswer(0) }
                        )
                        OptionButton(
                            option = question.options.getOrNull(1) ?: 0,
                            modifier = Modifier.weight(1f),
                            onClick = { onSubmitAnswer(1) }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OptionButton(
                            option = question.options.getOrNull(2) ?: 0,
                            modifier = Modifier.weight(1f),
                            onClick = { onSubmitAnswer(2) }
                        )
                        OptionButton(
                            option = question.options.getOrNull(3) ?: 0,
                            modifier = Modifier.weight(1f),
                            onClick = { onSubmitAnswer(3) }
                        )
                    }
                }
            } else {
                Text(text = "Preparing math challenge...")
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Game Over Dialog
        if (state.isGameOver) {
            AlertDialog(
                onDismissRequest = { /* force action */ },
                shape = RoundedCornerShape(24.dp),
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "🏆", fontSize = 28.sp)
                        Text(
                            text = "Blitz Completed!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Final Score: ${state.score} pts",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = SparkIndigo
                        )
                        val accuracy = if (state.totalQuestions > 0) (state.correctAnswers * 100) / state.totalQuestions else 0
                        Text(
                            text = "Accuracy: $accuracy% (${state.correctAnswers} / ${state.totalQuestions} correct)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Max Streak: ${state.maxStreak} 🔥",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = FlameOrange
                        )
                        val earnedCoins = maxOf(10, state.score / 10)
                        Text(
                            text = "+$earnedCoins Spark Coins added to your wallet! ⭐",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = SuccessGreen
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = onStartGame,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkIndigo)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Play Again")
                    }
                },
                dismissButton = {
                    OutlinedButton(onClick = onExit) {
                        Text("Back to Hub")
                    }
                }
            )
        }
    }
}

@Composable
fun OptionButton(
    option: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp)
            .testTag("math_option_$option"),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = "$option",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
