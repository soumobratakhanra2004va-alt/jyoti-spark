package com.example.ui.screens.home

import android.view.HapticFeedbackConstants
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.example.ui.components.AcademyLinks
import com.example.ui.components.GoogleBusinessReviewCard
import com.example.ui.components.SocialMediaTrafficRow
import com.example.ui.components.SparkyMood
import com.example.ui.components.SparkyStarCanvas
import com.example.ui.components.TutorQueryDirectCard
import com.example.ui.components.openFacebook
import com.example.ui.components.openGoogleBusinessReview
import com.example.ui.components.openGoogleDirections
import com.example.ui.components.openInstagram
import com.example.ui.theme.CardDark
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.FacebookBlue
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.InstagramOrange
import com.example.ui.theme.InstagramPink
import com.example.ui.theme.InstagramPurple
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.StarBackdropDeep
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarIceWhite
import com.example.ui.theme.StarLightBlue
import com.example.ui.theme.StarSkyBlue
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceDarkAlt
import com.example.ui.viewmodel.AppScreen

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
    val pendingHomework = homeworkList.filter { !it.isCompleted }
    val todayBatch = batches.firstOrNull()

    var showAskSheet by remember { mutableStateOf(false) }
    var showAcademySheet by remember { mutableStateOf(false) }
    var showChestCelebration by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceDark)
            .testTag("home_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Vibrant Sunset Hero Stage + Giant Interactive Golden Grad-Cap Sparky
        item {
            SparkyGraduationHeroStage(
                profile = profile,
                selectedClass = selectedClass,
                selectedLanguage = selectedLanguage,
                strings = strings,
                onSelectLanguage = onSelectLanguage,
                onProfileClick = { onNavigate(AppScreen.PROFILE) }
            )
        }

        // 2. Clean Scrollable Class 1–8 Pill Row (no extra header clutter)
        item {
            ClassSelectorRow(
                selectedClass = selectedClass,
                strings = strings,
                onSelectClass = { cls ->
                    view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                    onSelectClass(cls)
                }
            )
        }

        // 3. Big Bold 2×2 Illustrated Picture Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    VisualPortalTile(
                        imageRes = R.drawable.img_kids_puzzle_island,
                        title = strings.puzzleTitle,
                        badgeText = strings.puzzleBadge,
                        badgeColor = FlameGold,
                        borderColor = FlameGold,
                        contentDescription = "Daily Brain Puzzle with Sparky",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_brain_puzzle_banner"),
                        onClick = { onNavigate(AppScreen.BRAIN_PUZZLE) }
                    )
                    VisualPortalTile(
                        imageRes = R.drawable.img_kids_games_arena,
                        title = strings.gamesTitle,
                        badgeText = strings.gamesBadge,
                        badgeColor = FlameOrange,
                        borderColor = FlameOrange,
                        contentDescription = "Sparks Games Arena",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_games_portal_tile"),
                        onClick = { onNavigate(AppScreen.GAMES_HUB) }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    VisualPortalTile(
                        imageRes = R.drawable.img_kids_ask_buddy,
                        title = strings.askTitle,
                        badgeText = strings.askBadge,
                        badgeColor = NeonPink,
                        borderColor = NeonPink,
                        contentDescription = "Ask any study or tuition doubt",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_ask_portal_tile"),
                        onClick = { showAskSheet = true }
                    )
                    VisualPortalTile(
                        imageRes = R.drawable.img_kids_academy_hub,
                        title = strings.academyTitle,
                        badgeText = "★ 5.0 (2)",
                        badgeColor = StarLightBlue,
                        borderColor = StarLightBlue,
                        contentDescription = "Jyoti Tuition Academy Singur Info and Reviews",
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_academy_portal_tile"),
                        onClick = { showAcademySheet = true }
                    )
                }
            }
        }

        // 4. Sleek Daily Star Chest Bonus Banner (+50 Stars)
        item {
            DailyStarChestCard(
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

        // 5. Bold One-Tap Review + Directions + Instagram + Facebook Bar
        item {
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

        // 6. Giant Pulsing PLAY NOW! Button
        item {
            GiantPlayNowButton(
                label = strings.playNow,
                onClick = {
                    view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                    onNavigate(AppScreen.BRAIN_PUZZLE)
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    // Celebratory Daily Star Chest Popup with Bouncing Golden Grad-Cap Sparky
    if (showChestCelebration) {
        Dialog(onDismissRequest = { showChestCelebration = false }) {
            Card(
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = BorderStroke(2.5.dp, Brush.horizontalGradient(listOf(FlameGold, NeonPink, StarLightBlue))),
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
                    SparkyStarCanvas(
                        mood = SparkyMood.CELEBRATING,
                        size = 132.dp
                    )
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
                            contentColor = Color(0xFF2B1600)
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

    // Sleek Bottom Sheet: Full Instant Query Desk (Ask Buddy)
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

    // Sleek Bottom Sheet: Full GMB 5.0(2) Singur Profile + Directions + IG/FB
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
                item {
                    SocialMediaTrafficRow()
                }
                item {
                    Button(
                        onClick = {
                            showAcademySheet = false
                            onNavigate(AppScreen.TUITION_HUB)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FlameGold,
                            contentColor = Color(0xFF2B1800)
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
private fun SparkyGraduationHeroStage(
    profile: StudentProfile?,
    selectedClass: Int,
    selectedLanguage: AppLanguage,
    strings: HomeStrings,
    onSelectLanguage: (AppLanguage) -> Unit,
    onProfileClick: () -> Unit
) {
    val view = LocalView.current
    val name = profile?.name?.substringBefore(" ") ?: "Friend"
    val streak = profile?.streakDays ?: 1
    val coins = profile?.sparkCoins ?: 0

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
            .border(
                2.dp,
                Brush.horizontalGradient(listOf(FlameGold, FlameOrange, NeonPink, StarLightBlue)),
                RoundedCornerShape(30.dp)
            )
            .testTag("hero_banner_card"),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = R.drawable.img_sparky_warm_world,
                contentDescription = "Warm sunset cloud sky backdrop",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // Warm plum gradient overlay so labels stay crisp and legible
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xD6221124),
                                Color(0x963B1D34),
                                Color(0x221C101E)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                // Top Row: Language Switcher pinned cleanly right
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xCC290F45),
                        border = BorderStroke(1.2.dp, StarLightBlue.copy(alpha = 0.6f))
                    ) {
                        Row(
                            modifier = Modifier.padding(3.dp),
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            AppLanguage.entries.forEach { lang ->
                                val isSelected = lang == selectedLanguage
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) FlameGold else Color.Transparent,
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
                                        color = if (isSelected) Color(0xFF2B1600) else Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Main Hero Row: Super Clean Greeting Left + HUGE Golden Grad-Cap Sparky Right
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${strings.hiPrefix}, $name!",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xCC2E114D),
                            border = BorderStroke(1.5.dp, FlameGold),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clickable { onProfileClick() }
                        ) {
                            Text(
                                text = "⭐ $coins   🔥 ${streak}d",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = FlameGoldLight,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }

                    // Giant Interactive Golden Graduation-Cap Star Ambassador
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xDD2E114D),
                            border = BorderStroke(1.5.dp, FlameGold)
                        ) {
                            AnimatedContent(
                                targetState = bubbleText,
                                transitionSpec = { (fadeIn() + scaleIn()).togetherWith(fadeOut()) },
                                label = "sparky_cheer_swap"
                            ) { text ->
                                Text(
                                    text = text,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = FlameGoldLight,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        SparkyStarCanvas(
                            mood = currentMood,
                            size = 142.dp,
                            onClick = {
                                view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
                                tapCount++
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ClassSelectorRow(
    selectedClass: Int,
    strings: HomeStrings,
    onSelectClass: (Int) -> Unit
) {
    val classMeta = remember {
        listOf(
            1 to "⭐",
            2 to "🚀",
            3 to "⚡",
            4 to "🔬",
            5 to "🧮",
            6 to "🌍",
            7 to "🧪",
            8 to "🏆"
        )
    }

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(classMeta) { (num, emoji) ->
            val isSelected = num == selectedClass
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (isSelected) Color.Transparent else CardDarkElevated,
                border = BorderStroke(
                    if (isSelected) 2.2.dp else 1.5.dp,
                    if (isSelected) FlameGoldLight else DarkBorderColor
                ),
                modifier = Modifier
                    .height(52.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .then(
                        if (isSelected) {
                            Modifier.background(Brush.horizontalGradient(listOf(FlameGold, FlameOrange)))
                        } else Modifier
                    )
                    .clickable { onSelectClass(num) }
                    .testTag("class_pill_$num")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = emoji, fontSize = 18.sp)
                    Text(
                        text = "${strings.classPrefix} $num",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isSelected) Color(0xFF2B1600) else Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun VisualPortalTile(
    imageRes: Int,
    title: String,
    badgeText: String,
    badgeColor: Color,
    borderColor: Color,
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
            .aspectRatio(0.98f)
            .border(2.dp, borderColor, RoundedCornerShape(26.dp))
            .clip(RoundedCornerShape(26.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = CardDarkElevated)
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
                                Color.Transparent,
                                Color(0x88240D3A),
                                Color(0xCC1E0B30)
                            )
                        )
                    )
            )

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xCC221024),
                border = BorderStroke(1.2.dp, badgeColor),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
            ) {
                Text(
                    text = badgeText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = badgeColor,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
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
private fun DailyStarChestCard(
    isOpened: Boolean,
    strings: HomeStrings,
    onOpen: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "chest_wiggle")
    val wiggle by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(550, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "chest_angle"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                2.dp,
                if (isOpened) NeonGreen.copy(alpha = 0.55f) else FlameGold,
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
                        if (isOpened) listOf(Color(0xFF176152), Color(0xFF223E4F))
                        else listOf(Color(0xFFB32477), Color(0xFFFF6D3B))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 12.dp),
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
                        .size(48.dp)
                        .rotate(if (isOpened) 0f else wiggle)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isOpened) NeonGreen.copy(alpha = 0.25f)
                            else FlameGold
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isOpened) Icons.Default.CheckCircle else Icons.Default.CardGiftcard,
                        contentDescription = "Daily Star Chest",
                        tint = if (isOpened) NeonGreen else Color(0xFF2B1600),
                        modifier = Modifier.size(28.dp)
                    )
                }

                Text(
                    text = if (isOpened) strings.chestSubOpened else "${strings.chestTitle} (+50 ⭐)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Black,
                    color = if (isOpened) NeonGreen else Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = onOpen,
                enabled = !isOpened,
                colors = ButtonDefaults.buttonColors(
                    containerColor = FlameGold,
                    contentColor = Color(0xFF2B1600),
                    disabledContainerColor = NeonGreen.copy(alpha = 0.22f),
                    disabledContentColor = NeonGreen
                ),
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("daily_star_chest_button")
            ) {
                Text(
                    text = if (isOpened) strings.chestDoneBtn else strings.chestOpenBtn,
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp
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
            shape = RoundedCornerShape(18.dp),
            color = FlameGold,
            modifier = Modifier
                .weight(1f)
                .height(54.dp)
                .clip(RoundedCornerShape(18.dp))
                .clickable { onRateClick() }
                .testTag("home_quick_gmb_review_button")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Rate on Google",
                    tint = Color(0xFF2B1600),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (hasClaimedReward) strings.rated else strings.rateUs,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp,
                    color = Color(0xFF2B1600),
                    maxLines = 1
                )
            }
        }

        Surface(
            shape = CircleShape,
            color = CardDarkElevated,
            border = BorderStroke(1.5.dp, StarLightBlue.copy(alpha = 0.7f)),
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .clickable { onDirectionsClick() }
                .testTag("home_quick_directions_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Directions,
                    contentDescription = "Directions to Singur Academy",
                    tint = StarLightBlue,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Surface(
            shape = CircleShape,
            color = Color.Transparent,
            modifier = Modifier
                .size(54.dp)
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
                .size(54.dp)
                .clip(CircleShape)
                .clickable { onFacebookClick() }
                .testTag("home_quick_facebook_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "f",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
            }
        }
    }
}


@Composable
private fun GiantPlayNowButton(
    label: String,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "play_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.022f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "play_btn_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(pulseScale)
            .height(62.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(FlameGoldLight, FlameGold, FlameOrange)
                )
            )
            .border(2.dp, Color(0xFFFFF5C2), RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .testTag("hero_play_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play now",
                tint = Color(0xFF2B1600),
                modifier = Modifier.size(30.dp)
            )
            Text(
                text = label,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF2B1600),
                letterSpacing = 1.sp
            )
            Text(text = "✨", fontSize = 20.sp)
        }
    }
}
