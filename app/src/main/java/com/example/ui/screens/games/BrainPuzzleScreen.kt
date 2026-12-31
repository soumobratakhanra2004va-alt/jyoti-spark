package com.example.ui.screens.games

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.BrainPuzzle
import com.example.data.model.GradeTier
import com.example.data.repository.BrainPuzzleRepository
import com.example.ui.components.SparkyMascotCard
import com.example.ui.components.SparkyMood
import com.example.ui.components.SparkyStarCanvas
import com.example.ui.theme.CardDark
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.DarkSurfaceVariant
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
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.viewmodel.BrainPuzzleState

@Composable
fun BrainPuzzleScreen(
    state: BrainPuzzleState,
    onSelectTier: (GradeTier) -> Unit,
    onSelectPuzzle: (BrainPuzzle) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onToggleHint: () -> Unit,
    onDismissCelebration: () -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onExit() }

    val currentPuzzle = state.currentPuzzle
    val tierPuzzles = BrainPuzzleRepository.getPuzzlesForTier(state.selectedTier)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceDark)
            .testTag("brain_puzzle_screen")
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header with back button & score badge
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = onExit,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(CardDarkElevated)
                                .testTag("brain_puzzle_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Arena",
                                tint = Color.White
                            )
                        }

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Daily Brain Puzzle",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "⭐", fontSize = 20.sp)
                            }
                            Text(
                                text = "Class 1 to 8 · Jyoti Tuition Academy",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Virtual Sparks Earned Badge
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFF281C06),
                        border = androidx.compose.foundation.BorderStroke(1.dp, FlameGold.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "⭐", fontSize = 14.sp)
                            Text(
                                text = "+${state.earnedCoinsThisSession} Earned",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = FlameGoldLight
                            )
                        }
                    }
                }
            }

            // Grade Tier Selector Pills (Junior Class 1-3, Middle Class 4-5, Senior Class 6-8)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Choose Student Level (Class 1 to 8):",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GradeTier.entries.forEach { tier ->
                            val isSelected = tier == state.selectedTier
                            val activeBorder = when (tier) {
                                GradeTier.JUNIOR -> NeonGreen
                                GradeTier.MIDDLE -> NeonCyan
                                GradeTier.SENIOR -> NeonPurple
                            }

                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onSelectTier(tier) }
                                    .testTag("tier_button_${tier.name.lowercase()}"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) Color(0xFF1F2445) else CardDark
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) activeBorder else DarkBorderColor
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 10.dp, horizontal = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = tier.emoji,
                                        fontSize = 20.sp
                                    )
                                    Text(
                                        text = tier.classes,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = tier.label.split(" ").first(),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 10.sp,
                                        color = if (isSelected) activeBorder else DarkBorderColor
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Sparky Cartoon Mascot Speech Card
            item {
                SparkyMascotCard(
                    mood = state.mascotMood,
                    message = state.mascotMessage,
                    starSize = 74.dp
                )
            }

            // Daily Challenge Carousel Selector within Selected Tier
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Daily Quests (${state.selectedTier.classes}):",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${state.solvedPuzzleIds.intersect(tierPuzzles.map { it.id }.toSet()).size}/${tierPuzzles.size} Solved",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonAmber
                        )
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(vertical = 4.dp)
                    ) {
                        items(tierPuzzles) { puzzle ->
                            val isCurrent = currentPuzzle?.id == puzzle.id
                            val isSolved = state.solvedPuzzleIds.contains(puzzle.id)

                            Card(
                                modifier = Modifier
                                    .clickable { onSelectPuzzle(puzzle) }
                                    .testTag("puzzle_chip_${puzzle.id}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isCurrent) Color(0xFF23294E) else CardDark
                                ),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isCurrent) FlameGold else if (isSolved) NeonGreen else DarkBorderColor
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (isSolved) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Solved",
                                            tint = NeonGreen,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    } else {
                                        Text(text = puzzle.category.icon, fontSize = 14.sp)
                                    }
                                    Text(
                                        text = "Day ${puzzle.dayNumber}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isCurrent) FlameGoldLight else Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Current Active Puzzle Card
            if (currentPuzzle != null) {
                item {
                    val isSolved = state.solvedPuzzleIds.contains(currentPuzzle.id)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("active_puzzle_card"),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CardDarkElevated),
                        border = androidx.compose.foundation.BorderStroke(
                            1.5.dp,
                            if (isSolved) NeonGreen.copy(alpha = 0.6f) else DarkBorderColor
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            // Category & Reward Header
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF1E2442)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(text = currentPuzzle.category.icon, fontSize = 12.sp)
                                        Text(
                                            text = currentPuzzle.category.title,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = NeonCyan
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF2C2208)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(text = "🪙", fontSize = 12.sp)
                                        Text(
                                            text = "+${currentPuzzle.sparkCoinsReward} Sparks",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Black,
                                            color = FlameGold
                                        )
                                    }
                                }
                            }

                            // Puzzle Title
                            Text(
                                text = currentPuzzle.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )

                            // Fun Storyline
                            Text(
                                text = currentPuzzle.storyline,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            // Chalkboard / Neon Visual Equation Box
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color(0xFF0F1222), Color(0xFF151930))
                                        )
                                    )
                                    .border(1.5.dp, DarkBorderColor, RoundedCornerShape(16.dp))
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = currentPuzzle.visualEquation,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 20.sp,
                                        lineHeight = 28.sp
                                    ),
                                    fontWeight = FontWeight.Bold,
                                    color = NeonAmber,
                                    textAlign = TextAlign.Center
                                )
                            }

                            // Question prompt
                            Text(
                                text = currentPuzzle.question,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )

                            // 4 Option Buttons (Grid 2x2)
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                val optionLabels = listOf("A", "B", "C", "D")

                                currentPuzzle.options.chunked(2).forEachIndexed { rowIndex, pair ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        pair.forEachIndexed { colIndex, optionText ->
                                            val optionIndex = rowIndex * 2 + colIndex
                                            val isSelected = state.selectedOptionIndex == optionIndex
                                            val isChecked = state.isAnswerChecked
                                            val isCorrectAnswer = optionIndex == currentPuzzle.correctOptionIndex

                                            val btnBorderColor = when {
                                                isChecked && isCorrectAnswer -> NeonGreen
                                                isChecked && isSelected && !isCorrectAnswer -> NeonPink
                                                isSelected -> NeonCyan
                                                else -> DarkBorderColor
                                            }

                                            val btnBgColor = when {
                                                isChecked && isCorrectAnswer -> Color(0xFF103322)
                                                isChecked && isSelected && !isCorrectAnswer -> Color(0xFF38141F)
                                                isSelected -> Color(0xFF192A45)
                                                else -> CardDark
                                            }

                                            Card(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .clickable { onSelectOption(optionIndex) }
                                                    .testTag("puzzle_option_$optionIndex"),
                                                shape = RoundedCornerShape(14.dp),
                                                colors = CardDefaults.cardColors(containerColor = btnBgColor),
                                                border = androidx.compose.foundation.BorderStroke(1.5.dp, btnBorderColor)
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 12.dp, vertical = 12.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    Surface(
                                                        shape = CircleShape,
                                                        color = if (isSelected) NeonCyan else DarkSurfaceVariant,
                                                        modifier = Modifier.size(26.dp)
                                                    ) {
                                                        Box(contentAlignment = Alignment.Center) {
                                                            Text(
                                                                text = optionLabels.getOrElse(optionIndex) { "?" },
                                                                style = MaterialTheme.typography.labelSmall,
                                                                fontWeight = FontWeight.Black,
                                                                color = if (isSelected) Color(0xFF090A10) else Color.White
                                                            )
                                                        }
                                                    }

                                                    Text(
                                                        text = optionText,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color.White,
                                                        modifier = Modifier.weight(1f)
                                                    )

                                                    if (isChecked && isCorrectAnswer) {
                                                        Icon(
                                                            imageVector = Icons.Default.Check,
                                                            contentDescription = "Correct",
                                                            tint = NeonGreen,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                    } else if (isChecked && isSelected && !isCorrectAnswer) {
                                                        Icon(
                                                            imageVector = Icons.Default.Close,
                                                            contentDescription = "Wrong",
                                                            tint = NeonPink,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Action Row: Hint & Submit
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onToggleHint,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("toggle_hint_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, FlameGold)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Lightbulb,
                                        contentDescription = "Hint",
                                        tint = FlameGold,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (state.showHint) "Hide Hint" else "Need Clue?",
                                        color = FlameGoldLight,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Button(
                                    onClick = onSubmitAnswer,
                                    enabled = state.selectedOptionIndex != null,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("submit_puzzle_answer_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isSolved) NeonGreen else NeonCyan,
                                        disabledContainerColor = DarkSurfaceVariant
                                    )
                                ) {
                                    Icon(
                                        imageVector = if (isSolved) Icons.Default.CheckCircle else Icons.Default.PlayArrow,
                                        contentDescription = "Submit",
                                        tint = Color(0xFF090A10),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isSolved) "Solved ⭐" else "Check",
                                        color = Color(0xFF090A10),
                                        fontWeight = FontWeight.Black
                                    )
                                }
                            }

                            // Hint Reveal Box
                            AnimatedVisibility(visible = state.showHint) {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("hint_box"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF282310)),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, FlameGold.copy(alpha = 0.5f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(text = "💡", fontSize = 20.sp)
                                        Column {
                                            Text(
                                                text = "Cosmic Clue:",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = FlameGold
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = currentPuzzle.hint,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }

                            // Explanation Card (When answered or checked)
                            AnimatedVisibility(visible = state.isAnswerChecked) {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("puzzle_explanation_card"),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (state.isCorrect == true) Color(0xFF0F2B1C) else Color(0xFF2E131C)
                                    ),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (state.isCorrect == true) NeonGreen else NeonPink
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = if (state.isCorrect == true) "🎉 Correct Breakdown!" else "🤔 Solution Guide:",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (state.isCorrect == true) NeonGreen else NeonPink
                                            )
                                        }
                                        Text(
                                            text = currentPuzzle.funExplanation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color.White,
                                            lineHeight = 20.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Win Celebration Dialog with Confetti Burst and Sparky Cheering
        if (state.isCelebrationVisible && currentPuzzle != null) {
            Dialog(onDismissRequest = onDismissCelebration) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .testTag("brain_puzzle_celebration_dialog"),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF14172B)),
                    border = androidx.compose.foundation.BorderStroke(
                        2.dp,
                        Brush.linearGradient(
                            listOf(FlameGold, NeonGreen, NeonCyan)
                        )
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Cheering Sparky
                        SparkyStarCanvas(
                            mood = SparkyMood.CELEBRATING,
                            size = 96.dp
                        )

                        Text(
                            text = "STARRY SUCCESS! ⭐",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Black,
                            color = FlameGold
                        )

                        Text(
                            text = "You cracked today's ${currentPuzzle.gradeTier.label} challenge!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFF282008),
                            border = androidx.compose.foundation.BorderStroke(1.dp, FlameGold)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(text = "🪙", fontSize = 24.sp)
                                Column {
                                    Text(
                                        text = "+${currentPuzzle.sparkCoinsReward} Virtual Sparks",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Black,
                                        color = FlameGoldLight
                                    )
                                    Text(
                                        text = "Added to your Jyoti Academy profile!",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = onDismissCelebration,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("continue_after_win_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = FlameGold)
                        ) {
                            Text(
                                text = "Keep Shining! 🚀",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF1B1002)
                            )
                        }
                    }
                }
            }
        }
    }
}
