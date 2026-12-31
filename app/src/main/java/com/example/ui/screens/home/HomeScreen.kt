package com.example.ui.screens.home

import android.view.HapticFeedbackConstants
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.HomeworkItem
import com.example.data.model.StudentProfile
import com.example.data.model.TuitionBatch
import com.example.ui.components.GoogleBusinessReviewCard
import com.example.ui.components.SocialMediaTrafficRow
import com.example.ui.components.SparkyMood
import com.example.ui.components.SparkyStarCanvas
import com.example.ui.components.TutorQueryDirectCard
import com.example.ui.components.fluidElasticOverscroll
import com.example.ui.components.openFacebook
import com.example.ui.components.openGoogleBusinessReview
import com.example.ui.components.openGoogleDirections
import com.example.ui.components.openInstagram
import com.example.ui.theme.CardDark
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.CardTintBlue
import com.example.ui.theme.CardTintCyan
import com.example.ui.theme.CardTintGold
import com.example.ui.theme.CardTintViolet
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.FacebookBlue
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.InstagramOrange
import com.example.ui.theme.InstagramPink
import com.example.ui.theme.InstagramPurple
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.StarBackdropDeep
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarSkyBlue
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceDarkAlt
import com.example.ui.viewmodel.AppScreen
import kotlin.math.sin

/**
 * Funky, Fluid, Midnight-Navy Home Screen for Jyoti Sparks (Class 1–8).
 * - Always smoothly movable/scrollable with rubber-band overscroll feel.
 * - Sleek one-row Class 1–8 pill switcher that saves vertical space.
 * - Playful tilted sticker badges, floating neon sparkles, shimmering Play Now button,
 *   and bold 3D illustrated portal tiles.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    profile: StudentProfile?,
    batches: List<TuitionBatch>,
    homeworkList: List<HomeworkItem>,
    selectedClass: Int = 1,
    selectedLanguage: AppLanguage = AppLanguage.EN,
    hasOpenedDailyChest: Boolean = false,
    hasClaimedReviewReward: Boolean,
    onSelectClass: (Int) -> Unit = {},
    onSelectLanguage: (AppLanguage) -> Unit = {},
    onOpenDailyChest: () -> Int = { 0 },
    onReviewClaimed: () -> Unit,
    onNavigate: (AppScreen) -> Unit,
    onCompleteHomework: (HomeworkItem) -> Unit,
    onQuickSubmitQuery: ((question: String, subject: String) -> String)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current
    val strings = remember(selectedLanguage) { homeStringsFor(selectedLanguage) }
    val listState = rememberLazyListState()

    var showAskSheet by remember { mutableStateOf(false) }
    var showAcademySheet by remember { mutableStateOf(false) }
    var showChestCelebration by remember { mutableStateOf(false) }

    val heroScrollOffset by remember {
        derivedStateOf {
            if (listState.firstVisibleItemIndex == 0) {
                listState.firstVisibleItemScrollOffset.toFloat().coerceIn(0f, 520f)
            } else {
                520f
            }
        }
    }

    val ambient = rememberInfiniteTransition(label = "funky_bg")
    val drift by ambient.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(6800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "bg_drift"
    )

    // Midnight navy canvas with lively floating neon blooms matching reference grading
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceDark)
            .drawBehind {
                val swayX = sin(drift) * 32f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(StarSkyBlue.copy(alpha = 0.20f), Color.Transparent),
                        center = Offset(size.width * 0.85f + swayX, size.height * 0.08f),
                        radius = size.width * 0.82f
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(NeonPink.copy(alpha = 0.16f), Color.Transparent),
                        center = Offset(size.width * 0.12f - swayX, size.height * 0.44f),
                        radius = size.width * 0.72f
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(NeonPurple.copy(alpha = 0.18f), Color.Transparent),
                        center = Offset(size.width * 0.78f, size.height * 0.82f),
                        radius = size.width * 0.78f
                    )
                )
            }
            .testTag("home_screen")
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .fluidElasticOverscroll(maxPullPx = 180f, resistance = 0.52f),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 12.dp,
                bottom = 42.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Funky Animated Sparky Hero Stage with sticker tags & ambient confetti
            item(key = "hero_stage") {
                FunkySparkyHeroStage(
                    profile = profile,
                    selectedClass = selectedClass,
                    selectedLanguage = selectedLanguage,
                    strings = strings,
                    scrollOffset = heroScrollOffset,
                    driftPhase = drift,
                    onSelectLanguage = onSelectLanguage,
                    onProfileClick = { onNavigate(AppScreen.PROFILE) }
                )
            }

            // 2. Ultra-Compact Funky One-Row Class 1–8 Strip (takes minimal vertical space!)
            item(key = "class_strip") {
                CompactClassStrip(
                    selectedClass = selectedClass,
                    onSelectClass = { cls ->
                        view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                        onSelectClass(cls)
                    }
                )
            }

            // 3. Shimmering Funky PLAY NOW! Action Pill
            item(key = "play_now_cta") {
                FunkyPlayNowButton(
                    label = strings.playNow,
                    onClick = {
                        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                        onNavigate(AppScreen.BRAIN_PUZZLE)
                    }
                )
            }

            // 4. Funky 2×2 Sticker Portal Cards (spacious illustrated art + tilted glossy badges)
            item(key = "portal_row_top") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    FunkyPortalCard(
                        imageRes = R.drawable.img_kids_puzzle_island,
                        title = strings.puzzleTitle,
                        badgeText = strings.puzzleBadge,
                        badgeColor = FlameGold,
                        borderColor = FlameGold,
                        tintColor = CardTintGold,
                        badgeTilt = -4f,
                        contentDescription = "Daily Brain Puzzle with Sparky",
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .testTag("home_brain_puzzle_banner"),
                        onClick = { onNavigate(AppScreen.BRAIN_PUZZLE) }
                    )
                    FunkyPortalCard(
                        imageRes = R.drawable.img_kids_games_arena,
                        title = strings.gamesTitle,
                        badgeText = strings.gamesBadge,
                        badgeColor = NeonCyan,
                        borderColor = NeonCyan,
                        tintColor = CardTintCyan,
                        badgeTilt = 3.5f,
                        contentDescription = "Sparks Games Arena",
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .testTag("home_games_portal_tile"),
                        onClick = { onNavigate(AppScreen.GAMES_HUB) }
                    )
                }
            }

            item(key = "portal_row_bottom") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    FunkyPortalCard(
                        imageRes = R.drawable.img_kids_ask_buddy,
                        title = strings.askTitle,
                        badgeText = strings.askBadge,
                        badgeColor = ElectricBlue,
                        borderColor = ElectricBlue,
                        tintColor = CardTintBlue,
                        badgeTilt = 3f,
                        contentDescription = "Ask any study or tuition doubt",
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .testTag("home_ask_portal_tile"),
                        onClick = { showAskSheet = true }
                    )
                    FunkyPortalCard(
                        imageRes = R.drawable.img_kids_academy_hub,
                        title = strings.academyTitle,
                        badgeText = "★ 5.0",
                        badgeColor = NeonPurple,
                        borderColor = NeonPurple,
                        tintColor = CardTintViolet,
                        badgeTilt = -3.5f,
                        contentDescription = "Jyoti Tuition Academy Singur Info and Reviews",
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .testTag("home_academy_portal_tile"),
                        onClick = { showAcademySheet = true }
                    )
                }
            }

            // 5. Funky Daily Star Chest Strip
            item(key = "daily_star_chest") {
                FunkyDailyStarChest(
                    isOpened = hasOpenedDailyChest,
                    strings = strings,
                    onOpen = {
                        val gained = onOpenDailyChest()
                        if (gained > 0) {
                            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                            showChestCelebration = true
                        }
                    }
                )
            }

            // 6. Floating Review Us 5.0 + Directions + IG + FB Bar
            item(key = "review_social_bar") {
                QuickReviewAndSocialBar(
                    hasClaimedReward = hasClaimedReviewReward,
                    strings = strings,
                    onRateClick = {
                        openGoogleBusinessReview(context)
                        onReviewClaimed()
                    },
                    onInstagramClick = { openInstagram(context) },
                    onFacebookClick = { openFacebook(context) },
                    onDirectionsClick = { openGoogleDirections(context) }
                )
            }
        }
    }

    // Celebratory Daily Star Chest Popup with Bouncing Golden Grad-Cap Sparky
    if (showChestCelebration) {
        Dialog(onDismissRequest = { showChestCelebration = false }) {
            Card(
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = BorderStroke(2.5.dp, Brush.horizontalGradient(listOf(FlameGold, NeonPink, NeonCyan))),
                modifier = Modifier.testTag("chest_celebration_dialog")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(StarBackdropLight, StarBackdropMid, StarBackdropDeep)))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SparkyStarCanvas(mood = SparkyMood.CELEBRATING, size = 136.dp)
                    Text(
                        text = "+50 Stars! 🎉",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black,
                        color = FlameGold
                    )
                    Text(
                        text = strings.chestSubOpened,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = { showChestCelebration = false },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FlameGold,
                            contentColor = Color(0xFF141005)
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("chest_dialog_ok_button")
                    ) {
                        Text(strings.chestDoneBtn, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
            }
        }
    }

    // Full Instant Query Desk Bottom Sheet (Ask Buddy)
    if (showAskSheet) {
        ModalBottomSheet(
            onDismissRequest = { showAskSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = SurfaceDarkAlt,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SparkyStarCanvas(
                        mood = SparkyMood.THINKING,
                        size = 48.dp,
                        showBackdropGlow = false
                    )
                    Text(
                        text = "${strings.askTitle} · Sparky",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }
                TutorQueryDirectCard(
                    onAskInApp = {
                        showAskSheet = false
                        onNavigate(AppScreen.DOUBTS)
                    },
                    onQuickSubmitQuery = onQuickSubmitQuery
                )
            }
        }
    }

    // Full GMB 5.0(2) Singur Profile + Directions + IG/FB Bottom Sheet
    if (showAcademySheet) {
        ModalBottomSheet(
            onDismissRequest = { showAcademySheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = SurfaceDarkAlt,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    GoogleBusinessReviewCard(
                        onReviewClaimed = onReviewClaimed,
                        hasClaimedReward = hasClaimedReviewReward
                    )
                }
                item { SocialMediaTrafficRow() }
                item {
                    Button(
                        onClick = {
                            showAcademySheet = false
                            onNavigate(AppScreen.TUITION_HUB)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FlameGold,
                            contentColor = Color(0xFF141005)
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("sheet_open_tuition_hub_button")
                    ) {
                        Text("Open Full Tuition Hub", fontWeight = FontWeight.Black, fontSize = 15.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
private fun FunkySparkyHeroStage(
    profile: StudentProfile?,
    selectedClass: Int,
    selectedLanguage: AppLanguage,
    strings: HomeStrings,
    scrollOffset: Float,
    driftPhase: Float,
    onSelectLanguage: (AppLanguage) -> Unit,
    onProfileClick: () -> Unit
) {
    val view = LocalView.current
    val name = profile?.name?.substringBefore(" ") ?: "Friend"

    var tapCount by remember { mutableIntStateOf(0) }
    val moods = remember {
        listOf(
            SparkyMood.HAPPY,
            SparkyMood.CELEBRATING,
            SparkyMood.WINKING,
            SparkyMood.THINKING
        )
    }
    val currentMood = moods[tapCount % moods.size]
    val bubbleText = strings.sparkyCheers[tapCount % strings.sparkyCheers.size]

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_sparky_warm_world)
    } else {
        null
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .border(
                2.2.dp,
                Brush.horizontalGradient(listOf(NeonPink, NeonPurple, StarSkyBlue, NeonCyan)),
                RoundedCornerShape(30.dp)
            )
            .testTag("hero_banner_card"),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Dreamy sky backdrop with smooth scroll parallax
            AsyncImage(
                model = R.drawable.img_sparky_warm_world,
                contentDescription = "Sparky dream sky backdrop",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .scale(1.16f)
                    .graphicsLayer {
                        translationY = scrollOffset * 0.24f
                    }
            )

            // Crisp midnight navy atmospheric vignette
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x66080D1B),
                                Color(0x2E0E1629),
                                Color(0xE0080D1B)
                            )
                        )
                    )
            )

            // Playful floating neon confetti dots across the hero sky
            Canvas(modifier = Modifier.fillMaxSize()) {
                val confettiColors = listOf(FlameGold, NeonCyan, NeonPink, NeonPurple)
                for (i in 0 until 10) {
                    val x = size.width * ((i * 19 + 11) % 92 + 4) / 100f
                    val baseY = size.height * ((i * 27 + 9) % 78 + 8) / 100f
                    val y = baseY + sin(driftPhase * 1.5f + i) * 7f
                    drawCircle(
                        color = confettiColors[i % confettiColors.size].copy(alpha = 0.72f),
                        radius = (4f + (i % 3) * 2.2f),
                        center = Offset(x, y)
                    )
                }
            }

            // Top-left tilted funky class sticker pill
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = FlameGold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp)
                    .rotate(-3f)
                    .minimumInteractiveComponentSize()
                    .clickable { onProfileClick() }
            ) {
                Text(
                    text = "🎓 ${strings.classPrefix} $selectedClass · ${strings.classExplorerTitle(selectedClass)}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF141005),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }

            // Top-right compact EN | বাং | हिं switcher
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xDC0E1A30),
                border = BorderStroke(1.3.dp, DarkBorderColor),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(2.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    AppLanguage.entries.forEach { lang ->
                        val isSelected = lang == selectedLanguage
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) StarSkyBlue else Color.Transparent,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectLanguage(lang) }
                                .testTag("lang_chip_${lang.code.lowercase()}")
                        ) {
                            Text(
                                text = lang.chipLabel,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isSelected) Color(0xFF041424) else Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // Centerpiece Golden Grad-Cap Sparky Ambassador
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(top = 18.dp, bottom = 28.dp)
                    .graphicsLayer {
                        translationY = -(scrollOffset * 0.16f)
                    }
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xEE0F1C36),
                    border = BorderStroke(1.6.dp, NeonPink),
                    modifier = Modifier.rotate(2f)
                ) {
                    AnimatedContent(
                        targetState = bubbleText,
                        transitionSpec = { (fadeIn() + scaleIn()).togetherWith(fadeOut()) },
                        label = "sparky_cheer_swap"
                    ) { text ->
                        Text(
                            text = text,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = FlameGoldLight,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                SparkyStarCanvas(
                    mood = currentMood,
                    size = 156.dp,
                    onClick = {
                        view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                        tapCount++
                    }
                )
            }

            // Bottom bold funky greeting
            Text(
                text = "${strings.hiPrefix}, $name! ✨",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Black,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            )
        }
    }
}

/**
 * Sleek, super compact ONE-ROW Class 1–8 pill switcher (~52dp total height!)
 * Saves vertical space while keeping all Classes 1 to 8 funky, colorful, and effortlessly tappable.
 */
@Composable
private fun CompactClassStrip(
    selectedClass: Int,
    onSelectClass: (Int) -> Unit
) {
    val classes = remember {
        listOf(
            Triple(1, "⭐", FlameGold),
            Triple(2, "🚀", FlameOrange),
            Triple(3, "⚡", NeonPink),
            Triple(4, "🔬", NeonCyan),
            Triple(5, "🧮", ElectricBlue),
            Triple(6, "🌍", NeonGreen),
            Triple(7, "🧪", NeonPurple),
            Triple(8, "🏆", FlameGold)
        )
    }
    val rowState = rememberLazyListState()

    LaunchedEffect(selectedClass) {
        rowState.animateScrollToItem((selectedClass - 2).coerceAtLeast(0))
    }

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = CardDark,
        border = BorderStroke(1.4.dp, DarkBorderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Compact vertical/stacked tag showing full 1–8 range
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF172747),
                border = BorderStroke(1.dp, StarSkyBlue.copy(alpha = 0.55f))
            ) {
                Text(
                    text = "1–8",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = NeonCyan,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 8.dp)
                )
            }

            LazyRow(
                state = rowState,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(classes) { (num, emoji, accent) ->
                    val isSelected = num == selectedClass
                    val pillScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.06f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "class_pill_scale"
                    )

                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) Color.Transparent else CardDarkElevated,
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.2.dp,
                            color = if (isSelected) FlameGoldLight else accent.copy(alpha = 0.45f)
                        ),
                        modifier = Modifier
                            .scale(pillScale)
                            .height(48.dp)
                            .clip(CircleShape)
                            .then(
                                if (isSelected) {
                                    Modifier.background(
                                        Brush.horizontalGradient(listOf(FlameGold, FlameOrange))
                                    )
                                } else Modifier
                            )
                            .clickable { onSelectClass(num) }
                            .testTag("class_pill_$num")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = emoji, fontSize = 14.sp)
                            Text(
                                text = "$num",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isSelected) Color(0xFF141005) else Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FunkyPortalCard(
    imageRes: Int,
    title: String,
    badgeText: String,
    badgeColor: Color,
    borderColor: Color,
    tintColor: Color,
    badgeTilt: Float,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(imageRes)
    } else {
        null
    }

    Card(
        modifier = modifier
            .border(2.dp, borderColor.copy(alpha = 0.9f), RoundedCornerShape(26.dp))
            .clip(RoundedCornerShape(26.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = tintColor)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = imageRes,
                contentDescription = contentDescription,
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                tintColor.copy(alpha = 0.2f),
                                tintColor.copy(alpha = 0.72f),
                                Color(0xEE080D1B)
                            )
                        )
                    )
            )

            // Playful tilted glossy sticker badge
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = badgeColor,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .rotate(badgeTilt)
            ) {
                Text(
                    text = badgeText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF0B1222),
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            )
        }
    }
}

@Composable
private fun FunkyDailyStarChest(
    isOpened: Boolean,
    strings: HomeStrings,
    onOpen: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "chest_wiggle")
    val wiggle by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(520, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "chest_angle"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                2.dp,
                if (isOpened) {
                    Brush.horizontalGradient(listOf(NeonGreen, NeonCyan))
                } else {
                    Brush.horizontalGradient(listOf(NeonPink, FlameOrange, FlameGold))
                },
                RoundedCornerShape(24.dp)
            )
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = !isOpened) { onOpen() }
            .testTag("daily_star_chest_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        if (isOpened) listOf(Color(0xFF0D2E36), Color(0xFF101C33))
                        else listOf(Color(0xFF1E193E), Color(0xFF14213E))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .rotate(if (isOpened) 0f else wiggle)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isOpened) NeonGreen.copy(alpha = 0.22f) else FlameGold),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isOpened) Icons.Default.CheckCircle else Icons.Default.CardGiftcard,
                        contentDescription = "Daily Star Chest",
                        tint = if (isOpened) NeonGreen else Color(0xFF141005),
                        modifier = Modifier.size(26.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(
                        text = strings.chestTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = if (isOpened) NeonGreen else FlameGoldLight,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (isOpened) strings.chestSubOpened else "+50 ⭐ Bonus",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isOpened) NeonGreen else Color(0xFFB8C7DE),
                        maxLines = 1
                    )
                }
            }

            Button(
                onClick = onOpen,
                enabled = !isOpened,
                colors = ButtonDefaults.buttonColors(
                    containerColor = FlameGold,
                    contentColor = Color(0xFF141005),
                    disabledContainerColor = NeonGreen.copy(alpha = 0.2f),
                    disabledContentColor = NeonGreen
                ),
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("daily_star_chest_button")
            ) {
                Text(
                    text = if (isOpened) strings.chestDoneBtn else strings.chestOpenBtn,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun QuickReviewAndSocialBar(
    hasClaimedReward: Boolean,
    strings: HomeStrings,
    onRateClick: () -> Unit,
    onInstagramClick: () -> Unit,
    onFacebookClick: () -> Unit,
    onDirectionsClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = FlameGold,
            modifier = Modifier
                .weight(1f)
                .height(52.dp)
                .clip(RoundedCornerShape(20.dp))
                .clickable { onRateClick() }
                .testTag("home_quick_gmb_review_button")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Rate on Google",
                    tint = Color(0xFF141005),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (hasClaimedReward) strings.rated else strings.rateUs,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp,
                    color = Color(0xFF141005),
                    maxLines = 1
                )
            }
        }

        Surface(
            shape = CircleShape,
            color = CardDarkElevated,
            border = BorderStroke(1.8.dp, NeonCyan.copy(alpha = 0.8f)),
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .clickable { onDirectionsClick() }
                .testTag("home_quick_directions_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Directions,
                    contentDescription = "Directions to Singur Academy",
                    tint = NeonCyan,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Surface(
            shape = CircleShape,
            color = Color.Transparent,
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(InstagramPurple, InstagramPink, InstagramOrange)))
                .clickable { onInstagramClick() }
                .testTag("home_quick_instagram_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Instagram",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Surface(
            shape = CircleShape,
            color = FacebookBlue,
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .clickable { onFacebookClick() }
                .testTag("home_quick_facebook_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "f",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun FunkyPlayNowButton(
    label: String,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "play_fx")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.022f,
        animationSpec = infiniteRepeatable(
            animation = tween(920, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "play_btn_scale"
    )
    val shimmer by infiniteTransition.animateFloat(
        initialValue = -0.4f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "play_shimmer"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(pulseScale)
            .height(60.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(FlameGoldLight, FlameGold, FlameOrange)
                )
            )
            .drawBehind {
                val startX = size.width * shimmer
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.White.copy(alpha = 0.38f),
                            Color.Transparent
                        ),
                        start = Offset(startX - 120f, 0f),
                        end = Offset(startX + 120f, size.height)
                    )
                )
            }
            .border(2.2.dp, Color(0xFFFFF7C2), RoundedCornerShape(22.dp))
            .clickable { onClick() }
            .testTag("hero_play_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play now",
                tint = Color(0xFF141005),
                modifier = Modifier.size(30.dp)
            )
            Text(
                text = label,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF141005),
                letterSpacing = 1.2.sp
            )
            Text(text = "✨", fontSize = 18.sp)
        }
    }
}
