package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CardDark
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.FacebookBlue
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.GoogleMapsBlue
import com.example.ui.theme.GoogleMapsGreen
import com.example.ui.theme.GoogleMapsRed
import com.example.ui.theme.GoogleMapsYellow
import com.example.ui.theme.InstagramOrange
import com.example.ui.theme.InstagramPink
import com.example.ui.theme.InstagramPurple
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.WhatsAppGreen
import java.util.Calendar

object AcademyLinks {
    const val ACADEMY_NAME = "Jyoti Tuition Academy"
    const val ACADEMY_CATEGORY = "Tutoring service"
    const val ACADEMY_RATING_TEXT = "5.0"
    const val ACADEMY_REVIEW_COUNT = 2
    const val ACADEMY_TAGLINE = "5.0 (2) · Tutoring service"
    const val ACADEMY_ADDRESS = "Chatra Bowbazar, besides, Sheoraphuli, Singur, West Bengal"
    const val ACADEMY_SHORT_AREA = "Singur, West Bengal"
    const val ACADEMY_TIMINGS = "Closed · Opens 5 pm"
    const val APP_EDITION_TAG = "v2.5"

    // Exact Google Maps / GMB profile search & directions URLs targeting the 5.0(2) listing
    const val GMB_MAPS_URL =
        "https://www.google.com/maps/search/?api=1&query=Jyoti+Tuition+Academy+Chatra+Bowbazar+besides+Sheoraphuli+Singur+West+Bengal"
    const val GMB_DIRECTIONS_URL =
        "https://www.google.com/maps/dir/?api=1&destination=Jyoti+Tuition+Academy+Chatra+Bowbazar+Sheoraphuli+Singur+West+Bengal"
    const val GOOGLE_SEARCH_URL =
        "https://www.google.com/search?q=Jyoti+Tuition+Academy+Chatra+Bowbazar+besides+Sheoraphuli+Singur+West+Bengal+reviews"

    // Official Social Channels
    const val INSTAGRAM_HANDLE = "@jyoti_tuition_academy"
    const val INSTAGRAM_URL = "https://www.instagram.com/jyoti_tuition_academy/"
    const val FACEBOOK_URL = "https://www.facebook.com/jyotituitionacademy/"
    const val WHATSAPP_NUMBER = "919876543210"

    fun currentStatusLabel(): Pair<String, Boolean> {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return if (hour in 17..20) {
            "Open now · Evening batches" to true
        } else {
            "Closed · Opens 5 pm" to false
        }
    }
}

fun openExternalUrl(context: Context, url: String, preferredPackage: String? = null) {
    val uri = Uri.parse(url)
    if (preferredPackage != null) {
        try {
            val appIntent = Intent(Intent.ACTION_VIEW, uri).apply {
                setPackage(preferredPackage)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(appIntent)
            return
        } catch (_: Exception) {
            // Fall through to generic browser intent
        }
    }
    try {
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
        Toast.makeText(context, "Unable to open link on this device", Toast.LENGTH_SHORT).show()
    }
}

fun openGoogleBusinessReview(context: Context) {
    // Open Google Maps directly to the Singur listing, falling back to browser search for reviews
    val mapsUri = Uri.parse(AcademyLinks.GMB_MAPS_URL)
    try {
        val mapsIntent = Intent(Intent.ACTION_VIEW, mapsUri).apply {
            setPackage("com.google.android.apps.maps")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(mapsIntent)
    } catch (_: Exception) {
        openExternalUrl(context, AcademyLinks.GMB_MAPS_URL)
    }
}

fun openGoogleSearchProfile(context: Context) {
    openExternalUrl(context, AcademyLinks.GOOGLE_SEARCH_URL)
}

fun openGoogleDirections(context: Context) {
    openExternalUrl(context, AcademyLinks.GMB_DIRECTIONS_URL, "com.google.android.apps.maps")
}

fun openInstagram(context: Context) {
    openExternalUrl(context, AcademyLinks.INSTAGRAM_URL, "com.instagram.android")
}

fun openFacebook(context: Context) {
    openExternalUrl(context, AcademyLinks.FACEBOOK_URL, "com.facebook.katana")
}

fun openWhatsAppQuery(
    context: Context,
    initialText: String = "Hello Jyoti Tuition Academy (Singur)! I have a query about batches, doubts & admissions."
) {
    val encodedText = Uri.encode(initialText)
    val uri = Uri.parse("https://api.whatsapp.com/send?phone=${AcademyLinks.WHATSAPP_NUMBER}&text=$encodedText")
    openExternalUrl(context, uri.toString(), "com.whatsapp")
}

fun shareAcademyProfile(context: Context) {
    val shareText = buildString {
        appendLine("⭐ Jyoti Tuition Academy (${AcademyLinks.ACADEMY_TAGLINE})")
        appendLine("📍 ${AcademyLinks.ACADEMY_ADDRESS}")
        appendLine("🕒 Opens 5 pm · Classes 1 to 10")
        appendLine()
        appendLine("Rate us 5★ on Google: ${AcademyLinks.GMB_MAPS_URL}")
        appendLine("Instagram: ${AcademyLinks.INSTAGRAM_URL}")
        appendLine("Facebook: ${AcademyLinks.FACEBOOK_URL}")
    }
    try {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Jyoti Tuition Academy · Singur")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        val chooser = Intent.createChooser(intent, "Share Jyoti Tuition Academy").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    } catch (_: Exception) {
        Toast.makeText(context, "Unable to open share menu", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun GoogleBusinessReviewCard(
    onReviewClaimed: () -> Unit,
    hasClaimedReward: Boolean = false,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var previewStars by remember { mutableIntStateOf(5) }
    val (statusText, isOpenNow) = remember { AcademyLinks.currentStatusLabel() }

    val infiniteTransition = rememberInfiniteTransition(label = "gmb_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gmb_pulse_scale"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    listOf(GoogleMapsBlue, GoogleMapsRed, GoogleMapsYellow, GoogleMapsGreen)
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .testTag("gmb_review_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardDarkElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF191F3B), Color(0xFF111428))
                    )
                )
                .padding(18.dp)
        ) {
            // Top bar: Places badge + 5.0(2) + Reward pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFF0F2038),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GoogleMapsBlue.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "G", fontWeight = FontWeight.Black, color = GoogleMapsBlue, fontSize = 14.sp)
                            Text(text = "Places", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 11.sp)
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = GoogleMapsYellow.copy(alpha = 0.18f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GoogleMapsYellow.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "★ 5.0 (2)",
                            fontWeight = FontWeight.Black,
                            color = GoogleMapsYellow,
                            fontSize = 11.5.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (hasClaimedReward) NeonCyan.copy(alpha = 0.16f) else NeonGreen.copy(alpha = 0.16f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (hasClaimedReward) NeonCyan.copy(alpha = 0.4f) else NeonGreen.copy(alpha = 0.45f)
                    )
                ) {
                    Text(
                        text = if (hasClaimedReward) "VIP Rated ✓" else "+100 Sparks",
                        fontWeight = FontWeight.ExtraBold,
                        color = if (hasClaimedReward) NeonCyan else NeonGreen,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Exact GMB Listing Title & Category
            Text(
                text = AcademyLinks.ACADEMY_NAME,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
            Text(
                text = "5.0 (${AcademyLinks.ACADEMY_REVIEW_COUNT}) · ${AcademyLinks.ACADEMY_CATEGORY} · ${AcademyLinks.ACADEMY_SHORT_AREA}",
                style = MaterialTheme.typography.bodySmall,
                color = GoogleMapsYellow,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Address Row
            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Academy location",
                    tint = GoogleMapsRed,
                    modifier = Modifier
                        .size(16.dp)
                        .padding(top = 1.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = AcademyLinks.ACADEMY_ADDRESS,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Live Hours Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = "Opening hours",
                    tint = if (isOpenNow) NeonGreen else NeonPink,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isOpenNow) NeonGreen else NeonCyan,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "· Help grow our 2 reviews!",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Interactive 5-Star Rating Preview Bar
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0F1D34),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, DarkBorderColor, RoundedCornerShape(14.dp))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (previewStars == 5) "Tap to post 5★ review:" else "Selected $previewStars★ · Tap:",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        for (star in 1..5) {
                            val selected = star <= previewStars
                            val starScale by animateFloatAsState(
                                targetValue = if (selected) 1.15f else 0.9f,
                                animationSpec = spring(),
                                label = "star_$star"
                            )
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .clickable {
                                        previewStars = star
                                        openGoogleBusinessReview(context)
                                        onReviewClaimed()
                                    }
                                    .testTag("gmb_star_$star"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (selected) Icons.Default.Star else Icons.Outlined.StarOutline,
                                    contentDescription = "Rate $star stars on Google",
                                    tint = if (selected) GoogleMapsYellow else DarkBorderColor,
                                    modifier = Modifier
                                        .size(22.dp)
                                        .scale(starScale)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Primary Pulsing GMB Review Button
            Button(
                onClick = {
                    openGoogleBusinessReview(context)
                    onReviewClaimed()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(pulseScale)
                    .height(50.dp)
                    .testTag("rate_on_google_maps_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GoogleMapsBlue,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Default.RateReview,
                    contentDescription = null,
                    tint = GoogleMapsYellow,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (hasClaimedReward) "Open Google Profile (2 Reviews) ⭐" else "Rate 5.0 ⭐ on Google (+100 Sparks)",
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Secondary Row: Directions + Google Search + Share
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { openGoogleDirections(context) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("gmb_directions_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f)),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.Directions, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Directions", color = NeonCyan, fontWeight = FontWeight.Bold, fontSize = 12.sp, maxLines = 1)
                }

                OutlinedButton(
                    onClick = { openGoogleSearchProfile(context) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("gmb_google_search_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoogleMapsYellow.copy(alpha = 0.6f)),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = GoogleMapsYellow, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Search GMB", color = GoogleMapsYellow, fontWeight = FontWeight.Bold, fontSize = 12.sp, maxLines = 1)
                }

                OutlinedButton(
                    onClick = { shareAcademyProfile(context) },
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("gmb_share_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeonPurple.copy(alpha = 0.6f)),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(Icons.Default.Share, contentDescription = "Share academy links", tint = NeonPurple, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
fun SocialMediaTrafficRow(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "FOLLOW & JOIN THE COMMUNITY",
                style = MaterialTheme.typography.labelSmall,
                color = NeonCyan,
                letterSpacing = 1.2.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Tap to open app ↗",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Instagram Card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(112.dp)
                    .border(
                        1.dp,
                        Brush.linearGradient(listOf(InstagramPurple, InstagramPink, InstagramOrange)),
                        RoundedCornerShape(18.dp)
                    )
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { openInstagram(context) }
                    .testTag("instagram_link_card"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(112.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF4A1942), Color(0xFF9E1F54), Color(0xFFC85B24))
                            )
                        )
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.2f),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "📸", fontSize = 16.sp)
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = "Open Instagram",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Column {
                            Text(
                                text = "Instagram",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = "Reels, tricks & class highlights",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.9f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = AcademyLinks.INSTAGRAM_HANDLE,
                                style = MaterialTheme.typography.labelSmall,
                                color = FlameGoldLight,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Facebook Card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(112.dp)
                    .border(
                        1.dp,
                        Brush.linearGradient(listOf(FacebookBlue, NeonCyan.copy(alpha = 0.7f))),
                        RoundedCornerShape(18.dp)
                    )
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { openFacebook(context) }
                    .testTag("facebook_link_card"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(112.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF0E3570), Color(0xFF1877F2))
                            )
                        )
                        .padding(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.2f),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "📘", fontSize = 16.sp)
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = "Open Facebook",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Column {
                            Text(
                                text = "Facebook",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = "Notices, results & events",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.9f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Jyoti Tuition Academy",
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonCyan,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TutorQueryDirectCard(
    onAskInApp: () -> Unit,
    onQuickSubmitQuery: ((question: String, subject: String) -> String)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    var queryText by remember { mutableStateOf("") }
    var instantAnswer by remember { mutableStateOf<String?>(null) }
    var lastAsked by remember { mutableStateOf<String?>(null) }

    val quickChips = remember {
        listOf(
            "Batch timings (5 pm)?" to "Tuition Hub",
            "Address & Directions" to "Tuition Hub",
            "Fees & Admissions?" to "Tuition Hub",
            "Insta & FB links" to "Tuition Hub",
            "Pythagoras Theorem" to "Mathematics",
            "Ohm's Law" to "Science"
        )
    }

    fun submitQuery(text: String, subject: String = "Tuition Hub") {
        val cleaned = text.trim()
        if (cleaned.isEmpty()) return
        val answer = onQuickSubmitQuery?.invoke(cleaned, subject)
        lastAsked = cleaned
        instantAnswer = answer ?: "Saved! Open Doubt Desk or tap WhatsApp Tutor for instant help."
        queryText = ""
        focusManager.clearFocus()
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                1.5.dp,
                Brush.linearGradient(listOf(NeonGreen.copy(alpha = 0.7f), NeonCyan.copy(alpha = 0.6f), NeonPurple.copy(alpha = 0.5f))),
                RoundedCornerShape(22.dp)
            )
            .testTag("tutor_query_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF101C33))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = NeonGreen.copy(alpha = 0.16f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NeonGreen.copy(alpha = 0.5f)),
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = NeonGreen,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "Instant Query Desk",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = NeonGreen
                        )
                        Text(
                            text = "Ask right here · +15 Sparks per query",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = NeonAmber.copy(alpha = 0.18f)
                ) {
                    Text(
                        text = "FAST",
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonAmber,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Inline instant query input
            OutlinedTextField(
                value = queryText,
                onValueChange = { queryText = it },
                placeholder = {
                    Text(
                        text = "Ask fees, 5 pm batch, math doubt...",
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { submitQuery(queryText) }),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_quick_query_input"),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NeonCyan,
                    unfocusedBorderColor = DarkBorderColor,
                    focusedContainerColor = SurfaceDark,
                    unfocusedContainerColor = SurfaceDark,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (queryText.isNotBlank()) submitQuery(queryText) else onAskInApp()
                        },
                        modifier = Modifier.testTag("home_quick_query_send")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Send query",
                            tint = if (queryText.isNotBlank()) NeonCyan else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 1-Tap Quick Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(quickChips) { (label, subj) ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CardDarkElevated,
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorderColor),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { submitQuery(label, subj) }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            // Instant Answer Preview right on Home!
            AnimatedVisibility(
                visible = instantAnswer != null,
                enter = fadeIn() + expandVertically()
            ) {
                instantAnswer?.let { answer ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFF0C1A30),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                            .testTag("home_instant_answer_card")
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = NeonGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "Instant Answer · +15 Sparks",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (!lastAsked.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Q: $lastAsked",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonCyan
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = answer,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White,
                                lineHeight = 17.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val draft = lastAsked?.let {
                            "Hi Jyoti Tuition Academy! I asked: \"$it\". Can you help?"
                        } ?: "Hello Jyoti Tuition Academy (Singur)! I have a query regarding batches & admissions."
                        openWhatsAppQuery(context, draft)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_whatsapp_tutor_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
                ) {
                    Text("WhatsApp Tutor", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFF04210F))
                }

                Button(
                    onClick = onAskInApp,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("home_open_doubt_desk_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                ) {
                    Text("Full Doubt Desk ⚡", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                }
            }
        }
    }
}
