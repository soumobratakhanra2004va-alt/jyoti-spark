package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.StudentProfile
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.GoogleMapsYellow
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarLightBlue
import com.example.ui.theme.StarSkyBlue
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceDarkAlt
import com.example.ui.viewmodel.AppScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JyotiSparksTopBar(
    profile: StudentProfile?,
    currentScreen: AppScreen,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(modifier = modifier.background(SurfaceDark)) {
        TopAppBar(
            modifier = Modifier.testTag("app_top_bar"),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = SurfaceDark,
                titleContentColor = Color.White
            ),
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFF56CFFF), Color(0xFFA7F3D0), Color(0xFFFFD86B), Color(0xFFFF8EC7))
                                )
                            )
                            .border(1.5.dp, FlameGoldLight, RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        SparkyStarCanvas(
                            mood = SparkyMood.HAPPY,
                            size = 40.dp,
                            showBackdropGlow = false
                        )
                    }
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Jyoti Sparks",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = FlameGoldLight,
                                maxLines = 1
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = NeonPink.copy(alpha = 0.18f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, NeonPink.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = AcademyLinks.APP_EDITION_TAG,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = NeonPink,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                )
                            }
                        }
                        Text(
                            text = "Jyoti Tuition · Singur",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            },
            actions = {
                if (profile != null) {
                    // Direct GMB 5.0(2) shortcut pill
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = GoogleMapsYellow.copy(alpha = 0.16f),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .border(1.dp, GoogleMapsYellow.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { openGoogleBusinessReview(context) }
                            .testTag("topbar_gmb_pill")
                    ) {
                        Text(
                            text = "★ 5.0",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = GoogleMapsYellow,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(4.dp))

                    // Spark Coins Badge
                    SparkCoinBadge(coins = profile.sparkCoins)

                    Spacer(modifier = Modifier.width(6.dp))

                    // Avatar Click (48dp touch target)
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(StarBackdropMid)
                            .border(1.5.dp, StarLightBlue.copy(alpha = 0.75f), CircleShape)
                            .clickable { onProfileClick() }
                            .testTag("profile_avatar_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = profile.avatarEmoji, fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        )
        // Subtle warm sunset hairline divider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.5.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            FlameGold.copy(alpha = 0.55f),
                            NeonPink.copy(alpha = 0.5f),
                            StarLightBlue.copy(alpha = 0.5f),
                            Color.Transparent
                        )
                    )
                )
        )
    }
}

@Composable
fun FlameStreakBadge(streakDays: Int, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = FlameOrange.copy(alpha = 0.2f),
        modifier = modifier.border(1.dp, FlameOrange.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(text = "🔥", fontSize = 12.sp)
            Text(
                text = "${streakDays}d",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp,
                color = FlameGoldLight
            )
        }
    }
}

@Composable
fun SparkCoinBadge(coins: Int, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = NeonAmber.copy(alpha = 0.18f),
        modifier = modifier.border(1.dp, NeonAmber.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(text = "⭐", fontSize = 11.sp)
            Text(
                text = "$coins",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp,
                color = NeonAmber
            )
        }
    }
}

@Composable
fun JyotiSparksBottomNav(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    pendingHomeworkCount: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.background(SurfaceDarkAlt)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.5.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            FlameGold.copy(alpha = 0.45f),
                            FlameOrange.copy(alpha = 0.45f),
                            NeonPink.copy(alpha = 0.45f),
                            StarLightBlue.copy(alpha = 0.45f)
                        )
                    )
                )
        )
        NavigationBar(
            modifier = Modifier.testTag("bottom_nav_bar"),
            containerColor = SurfaceDarkAlt,
            tonalElevation = 8.dp
        ) {
            val isHome = currentScreen == AppScreen.HOME
            val isGames = currentScreen in listOf(
                AppScreen.GAMES_HUB,
                AppScreen.BRAIN_PUZZLE,
                AppScreen.MATH_GAME,
                AppScreen.WORD_GAME,
                AppScreen.SCIENCE_GAME,
                AppScreen.MEMORY_GAME
            )
            val isTuition = currentScreen in listOf(
                AppScreen.TUITION_HUB,
                AppScreen.HOMEWORK,
                AppScreen.STUDY_NOTES,
                AppScreen.DOUBTS,
                AppScreen.ATTENDANCE
            )
            val isProfile = currentScreen == AppScreen.PROFILE

            NavigationBarItem(
                selected = isHome,
                onClick = { onNavigate(AppScreen.HOME) },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text("Home", fontWeight = FontWeight.Bold) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = StarLightBlue,
                    selectedTextColor = StarLightBlue,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = StarSkyBlue.copy(alpha = 0.28f)
                ),
                modifier = Modifier.testTag("nav_home")
            )

            NavigationBarItem(
                selected = isGames,
                onClick = { onNavigate(AppScreen.GAMES_HUB) },
                icon = { Icon(Icons.Default.SportsEsports, contentDescription = "Sparks Games") },
                label = { Text("Games", fontWeight = FontWeight.Bold) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NeonAmber,
                    selectedTextColor = NeonAmber,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = NeonAmber.copy(alpha = 0.26f)
                ),
                modifier = Modifier.testTag("nav_games")
            )

            NavigationBarItem(
                selected = isTuition,
                onClick = { onNavigate(AppScreen.TUITION_HUB) },
                icon = {
                    if (pendingHomeworkCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(containerColor = NeonPink) {
                                    Text("$pendingHomeworkCount", color = Color.White)
                                }
                            }
                        ) {
                            Icon(Icons.Default.School, contentDescription = "Tuition Hub")
                        }
                    } else {
                        Icon(Icons.Default.School, contentDescription = "Tuition Hub")
                    }
                },
                label = { Text("Tuition", fontWeight = FontWeight.Bold) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NeonPurple,
                    selectedTextColor = NeonPurple,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = NeonPurple.copy(alpha = 0.28f)
                ),
                modifier = Modifier.testTag("nav_tuition")
            )

            NavigationBarItem(
                selected = isProfile,
                onClick = { onNavigate(AppScreen.PROFILE) },
                icon = { Icon(Icons.Default.Person, contentDescription = "Profile & Badges") },
                label = { Text("Profile", fontWeight = FontWeight.Bold) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NeonGreen,
                    selectedTextColor = NeonGreen,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = NeonGreen.copy(alpha = 0.24f)
                ),
                modifier = Modifier.testTag("nav_profile")
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(18.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Brush.verticalGradient(listOf(NeonCyan, NeonPurple)))
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (actionText != null && onActionClick != null) {
            Box(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onActionClick() }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan
                )
            }
        }
    }
}
