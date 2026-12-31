package com.example.ui.screens.profile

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
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AchievementBadge
import com.example.data.model.StudentProfile
import com.example.ui.components.GoogleBusinessReviewCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.SocialMediaTrafficRow
import com.example.ui.components.SparkyMood
import com.example.ui.components.SparkyStarCanvas
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.MathPurple
import com.example.ui.theme.MathPurpleContainer
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ScienceTeal
import com.example.ui.theme.ScienceTealContainer
import com.example.ui.theme.SparkIndigo
import com.example.ui.theme.SparkIndigoContainer
import com.example.ui.theme.StarBackdropDeep
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarLightBlue
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark

@Composable
fun ProfileScreen(
    profile: StudentProfile?,
    badges: List<AchievementBadge>,
    hasClaimedReviewReward: Boolean,
    onReviewClaimed: () -> Unit,
    onUpdateProfile: (name: String, grade: String, avatar: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showEditDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceDark)
            .testTag("profile_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Profile Header Card
        item {
            ProfileHeroCard(
                profile = profile,
                onEditClick = { showEditDialog = true }
            )
        }

        // Stats Overview Row
        item {
            StatsOverviewGrid(profile = profile)
        }

        // Google Review Mission & Socials
        item {
            GoogleBusinessReviewCard(
                onReviewClaimed = onReviewClaimed,
                hasClaimedReward = hasClaimedReviewReward
            )
        }

        item {
            SocialMediaTrafficRow()
        }

        // Achievements & Badges
        item {
            SectionHeader(
                title = "Badges & Achievements 🏆 (${badges.count { it.isUnlocked }}/${badges.size} Unlocked)"
            )
        }

        items(badges) { badge ->
            BadgeRowCard(badge = badge)
        }

        // Tuition Class Leaderboard
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionHeader(title = "Batch Leaderboard (Class 8 · Singur)")
            TuitionLeaderboardCard(profile = profile)
        }
    }

    if (showEditDialog && profile != null) {
        EditProfileDialog(
            currentProfile = profile,
            onDismiss = { showEditDialog = false },
            onConfirm = { name, grade, avatar ->
                onUpdateProfile(name, grade, avatar)
                showEditDialog = false
            }
        )
    }
}

@Composable
fun ProfileHeroCard(
    profile: StudentProfile?,
    onEditClick: () -> Unit
) {
    val name = profile?.name ?: "Student"
    val grade = profile?.grade ?: "Class 8"
    val avatar = profile?.avatarEmoji ?: "🚀"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.5.dp, StarLightBlue.copy(alpha = 0.7f), RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    androidx.compose.ui.graphics.Brush.linearGradient(
                        listOf(StarBackdropLight, StarBackdropMid, StarBackdropDeep)
                    )
                )
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF1E243E),
                    modifier = Modifier
                        .size(64.dp)
                        .border(1.5.dp, NeonCyan, CircleShape)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = avatar, fontSize = 32.sp)
                    }
                }

                Column {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Text(
                        text = "$grade · Jyoti Tuition Academy",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NeonCyan,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = FlameOrange.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "🔥 ${profile?.streakDays ?: 1} Days Learning Streak",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = FlameGoldLight,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                SparkyStarCanvas(
                    mood = SparkyMood.WINKING,
                    size = 46.dp,
                    showBackdropGlow = false
                )
                Button(
                    onClick = onEditClick,
                    colors = ButtonDefaults.buttonColors(containerColor = StarBackdropDeep),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StarLightBlue.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("edit_profile_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        tint = StarLightBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Edit",
                        fontWeight = FontWeight.Bold,
                        color = StarLightBlue,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun StatsOverviewGrid(profile: StudentProfile?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatBox(
            emoji = "⭐",
            value = "${profile?.sparkCoins ?: 0}",
            label = "Spark Coins",
            bgColor = Color(0xFF281E12),
            textColor = NeonAmber,
            modifier = Modifier.weight(1f)
        )
        StatBox(
            emoji = "🎮",
            value = "${profile?.totalGamesPlayed ?: 0}",
            label = "Games Played",
            bgColor = Color(0xFF1F1235),
            textColor = NeonPurple,
            modifier = Modifier.weight(1f)
        )
        StatBox(
            emoji = "📝",
            value = "${profile?.homeworkDoneCount ?: 0}",
            label = "Assignments",
            bgColor = Color(0xFF112638),
            textColor = NeonCyan,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatBox(
    emoji: String,
    value: String,
    label: String,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.border(1.dp, textColor.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                color = textColor
            )
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun BadgeRowCard(badge: AchievementBadge) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, if (badge.isUnlocked) NeonAmber.copy(alpha = 0.5f) else DarkBorderColor, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (badge.isUnlocked) CardDarkElevated else Color(0xFF0F111D)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (badge.isUnlocked) 2.dp else 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (badge.isUnlocked) NeonAmber.copy(alpha = 0.2f) else Color(0xFF1E2238),
                modifier = Modifier
                    .size(46.dp)
                    .border(1.dp, if (badge.isUnlocked) NeonAmber else Color.Transparent, CircleShape)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (badge.isUnlocked) {
                        Text(text = badge.iconEmoji, fontSize = 24.sp)
                    } else {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = badge.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (badge.isUnlocked) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (badge.isUnlocked) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = NeonAmber.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "UNLOCKED ⚡",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 10.sp,
                                color = NeonAmber,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    } else {
                        Text(
                            text = "${badge.currentProgress}/${badge.requiredProgress}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = badge.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (!badge.isUnlocked) {
                    Spacer(modifier = Modifier.height(6.dp))
                    val progressRatio = badge.currentProgress.toFloat() / badge.requiredProgress.toFloat()
                    LinearProgressIndicator(
                        progress = { progressRatio.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = NeonCyan,
                        trackColor = Color(0xFF1E2238)
                    )
                }
            }
        }
    }
}

@Composable
fun TuitionLeaderboardCard(profile: StudentProfile?) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, DarkBorderColor, RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardDarkElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            val userCoins = profile?.sparkCoins ?: 420
            val leaders = listOf(
                Triple("🥇 1st", "Aarav Sharma (You)", "$userCoins Sparks"),
                Triple("🥈 2nd", "Priya Patel", "380 Sparks"),
                Triple("🥉 3rd", "Rohan Gupta", "345 Sparks"),
                Triple("4th", "Sneha Sen", "310 Sparks")
            )

            leaders.forEachIndexed { index, (rank, name, sparks) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = rank,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = name,
                            fontWeight = if (index == 0) FontWeight.ExtraBold else FontWeight.Medium,
                            color = if (index == 0) NeonCyan else Color.White
                        )
                    }
                    Text(
                        text = sparks,
                        fontWeight = FontWeight.ExtraBold,
                        color = NeonAmber,
                        fontSize = 13.sp
                    )
                }
                if (index < leaders.size - 1) {
                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(DarkBorderColor)
                    )
                }
            }
        }
    }
}

@Composable
fun EditProfileDialog(
    currentProfile: StudentProfile,
    onDismiss: () -> Unit,
    onConfirm: (name: String, grade: String, avatar: String) -> Unit
) {
    var name by remember { mutableStateOf(currentProfile.name) }
    var grade by remember { mutableStateOf(currentProfile.grade) }
    var avatar by remember { mutableStateOf(currentProfile.avatarEmoji) }

    val avatarOptions = listOf("🚀", "⭐", "🦊", "🦁", "🦉", "⚡", "🎓", "🌟")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Student Profile", fontWeight = FontWeight.Bold, color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Student Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Select Class (1 to 8):",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = NeonAmber
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items((1..8).toList()) { num ->
                        val label = "Class $num"
                        val isSelected = grade.equals(label, ignoreCase = true)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSelected) NeonAmber else CardDarkElevated,
                            modifier = Modifier
                                .height(48.dp)
                                .border(
                                    1.2.dp,
                                    if (isSelected) NeonAmber else Color(0xFF273859),
                                    RoundedCornerShape(14.dp)
                                )
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { grade = label }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 14.dp)
                            ) {
                                Text(
                                    text = label,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = if (isSelected) Color(0xFF141005) else Color.White
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "Select Avatar Mascot:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = NeonAmber
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(avatarOptions) { emoji ->
                        Surface(
                            shape = CircleShape,
                            color = if (avatar == emoji) NeonCyan.copy(alpha = 0.25f) else Color(0xFF1E2238),
                            modifier = Modifier
                                .size(44.dp)
                                .border(1.dp, if (avatar == emoji) NeonCyan else Color.Transparent, CircleShape)
                                .clip(CircleShape)
                                .clickable { avatar = emoji }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = emoji, fontSize = 22.sp)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onConfirm(name, grade, avatar)
                    }
                },
                enabled = name.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color(0xFF041824))
            ) {
                Text("Save Profile", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
