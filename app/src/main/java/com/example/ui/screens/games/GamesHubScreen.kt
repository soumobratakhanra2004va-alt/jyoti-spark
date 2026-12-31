package com.example.ui.screens.games

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.GameScoreRecord
import com.example.ui.components.SectionHeader
import com.example.ui.components.SparkyMood
import com.example.ui.components.SparkyStarCanvas
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.SparkIndigo
import com.example.ui.theme.SparkIndigoContainer
import com.example.ui.theme.StarBackdropDeep
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarLightBlue
import com.example.ui.theme.StarSkyBlue
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.viewmodel.AppScreen

@Composable
fun GamesHubScreen(
    scores: List<GameScoreRecord>,
    onLaunchGame: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val mathScores = scores.filter { it.gameType == "MATH_RUSH" }
    val mathHigh = mathScores.maxOfOrNull { it.score } ?: 0

    val wordScores = scores.filter { it.gameType == "WORD_SPARK" }
    val wordHigh = wordScores.maxOfOrNull { it.score } ?: 0

    val sciScores = scores.filter { it.gameType == "SCIENCE_LAB" }
    val sciHigh = sciScores.maxOfOrNull { it.score } ?: 0

    val memScores = scores.filter { it.gameType == "MEMORY_SPARK" }
    val memHigh = memScores.maxOfOrNull { it.score } ?: 0

    val brainScores = scores.filter { it.gameType == "BRAIN_PUZZLE" }
    val brainSolvedCount = brainScores.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceDark)
            .testTag("games_hub_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Sparks Games Arena 🎮",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = NeonCyan
                )
                Text(
                    text = "High-energy brainpower drills · Powered by Jyoti Tuition Academy",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Featured Daily Star Quest: Brain Puzzle (Class 1 to 8)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLaunchGame(AppScreen.BRAIN_PUZZLE) }
                    .testTag("games_hub_brain_puzzle_card"),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = androidx.compose.foundation.BorderStroke(
                    2.dp,
                    Brush.horizontalGradient(listOf(FlameGold, FlameOrange, StarLightBlue))
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(StarBackdropLight, StarBackdropMid, StarBackdropDeep)
                            )
                        )
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    SparkyStarCanvas(
                        mood = SparkyMood.CELEBRATING,
                        size = 86.dp
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFF2F2107)
                            ) {
                                Text(
                                    text = "DAILY SPECIAL",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Black,
                                    color = FlameGold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = "Class 1 to 8",
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonCyan,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Daily Brain Puzzle ⭐",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )

                        Text(
                            text = "Daily math & logic quests tailored for Juniors, Explorers & Champions. Win +60 to +100 virtual sparks!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = "🪙", fontSize = 12.sp)
                                Text(
                                    text = "$brainSolvedCount Solved",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = FlameGoldLight,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Button(
                                onClick = { onLaunchGame(AppScreen.BRAIN_PUZZLE) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = FlameGold,
                                    contentColor = Color(0xFF1F1202)
                                ),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Text(text = "Play Quest ⭐", fontWeight = FontWeight.Black, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Game 1: Math Blitz
        item {
            GameCard(
                title = "Math Sparks Blitz",
                description = "45-second arithmetic speed drill! Build combo multipliers and beat your highest score.",
                emoji = "⚡",
                tag = "Speed Run",
                highScore = mathHigh,
                gradient = listOf(Color(0xFF4F46E5), Color(0xFF7C3AED), Color(0xFFC026D3)),
                onPlay = { onLaunchGame(AppScreen.MATH_GAME) }
            )
        }

        // Game 2: Word Quest
        item {
            GameCard(
                title = "Word Spark Quest",
                description = "Unscramble academic vocabulary in Science, Math, and English with definition clues.",
                emoji = "🔤",
                tag = "Vocab Boost",
                highScore = wordHigh,
                gradient = listOf(Color(0xFF0D9488), Color(0xFF059669), Color(0xFF00F0FF)),
                onPlay = { onLaunchGame(AppScreen.WORD_GAME) }
            )
        }

        // Game 3: Science Lab Quiz
        item {
            GameCard(
                title = "Science Lab Quiz",
                description = "Curriculum questions with comprehensive explanations for optics, electricity & biology.",
                emoji = "🔬",
                tag = "Curriculum",
                highScore = sciHigh,
                gradient = listOf(Color(0xFFD97706), Color(0xFFEA580C), Color(0xFFFF007F)),
                onPlay = { onLaunchGame(AppScreen.SCIENCE_GAME) }
            )
        }

        // Game 4: Memory Spark Match
        item {
            GameCard(
                title = "Brain Spark Match",
                description = "Flip and pair formulas, chemical formulas, and fractions before time runs out!",
                emoji = "🧩",
                tag = "Memory",
                highScore = memHigh,
                gradient = listOf(Color(0xFF9333EA), Color(0xFF7C3AED), Color(0xFF4F46E5)),
                onPlay = { onLaunchGame(AppScreen.MEMORY_GAME) }
            )
        }

        // Recent Games Log
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(title = "Recent Game Results")
        }

        if (scores.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CardDarkElevated,
                    modifier = Modifier.fillMaxWidth().border(1.dp, DarkBorderColor, RoundedCornerShape(12.dp))
                ) {
                    Text(
                        text = "Play your first game above to see your scores and earn Spark Coins!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(scores.take(5)) { record ->
                ScoreHistoryRow(record = record)
            }
        }
    }
}

@Composable
fun GameCard(
    title: String,
    description: String,
    emoji: String,
    tag: String,
    highScore: Int,
    gradient: List<Color>,
    onPlay: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.5.dp, gradient[0].copy(alpha = 0.6f), RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .clickable { onPlay() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(gradient))
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.Black.copy(alpha = 0.35f),
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = emoji, fontSize = 24.sp)
                            }
                        }
                        Column {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.Black.copy(alpha = 0.3f)
                            ) {
                                Text(
                                    text = tag,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    if (highScore > 0) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.Black.copy(alpha = 0.4f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(text = "👑", fontSize = 12.sp)
                                Text(
                                    text = "$highScore",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.sp,
                                    color = NeonAmber
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.95f),
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Earn up to +100 Spark Coins ⭐",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Button(
                        onClick = onPlay,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF0F172A)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(text = "Play Now", fontWeight = FontWeight.ExtraBold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScoreHistoryRow(record: GameScoreRecord) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, DarkBorderColor, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardDarkElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val emoji = when (record.gameType) {
                    "MATH_RUSH" -> "⚡"
                    "WORD_SPARK" -> "🔤"
                    "SCIENCE_LAB" -> "🔬"
                    else -> "🧩"
                }
                Text(text = emoji, fontSize = 22.sp)
                Column {
                    val name = when (record.gameType) {
                        "MATH_RUSH" -> "Math Sparks Blitz"
                        "WORD_SPARK" -> "Word Spark Quest"
                        "SCIENCE_LAB" -> "Science Lab Quiz"
                        else -> "Brain Spark Match"
                    }
                    Text(
                        text = name,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "${record.accuracy}% Accuracy · Streak ${record.maxStreak}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${record.score} pts",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = NeonCyan
                )
                Text(
                    text = "+${record.sparkCoinsEarned} ⭐",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = NeonAmber
                )
            }
        }
    }
}
