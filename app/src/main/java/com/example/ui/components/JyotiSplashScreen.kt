package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.StarSkyBlue
import com.example.ui.theme.SurfaceDark
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

/**
 * Branded Loading Screen featuring the official Jyoti Tuition Academy logo
 * ("Brighter Learning, Better Tomorrow") alongside our animated golden grad-cap Sparky.
 * Used both on initial app startup and briefly when loading games.
 */
@Composable
fun JyotiSplashScreen(
    subtitle: String = "Loading your funky learning world…",
    durationMillis: Long = 1850L,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val logoScale = remember { Animatable(0.72f) }
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        logoScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    LaunchedEffect(durationMillis) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = (durationMillis - 120L).coerceAtLeast(300L).toInt(),
                easing = FastOutSlowInEasing
            )
        )
        delay(120L)
        onFinished()
    }

    val infinite = rememberInfiniteTransition(label = "splash_glow")
    val glowPulse by infinite.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_scale"
    )
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sparkle_orbit"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A1124),
                        SurfaceDark,
                        Color(0xFF0D1833)
                    )
                )
            )
            .testTag("jyoti_splash_screen"),
        contentAlignment = Alignment.Center
    ) {
        // Floating funky neon star sparkles around the center
        Canvas(modifier = Modifier.fillMaxSize()) {
            val colors = listOf(FlameGold, NeonCyan, NeonPink, NeonPurple, StarSkyBlue)
            val cx = size.width / 2f
            val cy = size.height * 0.44f
            for (i in 0 until 14) {
                val angle = phase + (i * (Math.PI.toFloat() * 2f) / 14f)
                val rx = size.width * (0.28f + (i % 3) * 0.08f)
                val ry = size.height * (0.18f + (i % 4) * 0.06f)
                val x = cx + cos(angle) * rx
                val y = cy + sin(angle) * ry
                val r = (5f + (i % 3) * 3f) * (0.75f + 0.25f * sin(phase * 2f + i))
                drawCircle(
                    color = colors[i % colors.size].copy(alpha = 0.55f),
                    radius = r,
                    center = Offset(x, y),
                    style = Fill
                )
            }

            // Warm golden-amber radial flame bloom behind the official logo
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FlameGold.copy(alpha = 0.24f),
                        FlameOrange.copy(alpha = 0.12f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy - 20f),
                    radius = size.minDimension * 0.52f * glowPulse
                )
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        StarSkyBlue.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = Offset(cx, size.height * 0.72f),
                    radius = size.minDimension * 0.45f
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Cheering golden graduation-cap Sparky hovering right above the logo
            SparkyStarCanvas(
                mood = SparkyMood.CELEBRATING,
                size = 112.dp,
                showBackdropGlow = false
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Official Jyoti Tuition Academy Logo Card
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color(0xFFF6EFE6),
                shadowElevation = 18.dp,
                border = BorderStroke(
                    3.dp,
                    Brush.horizontalGradient(listOf(FlameGold, FlameOrange, NeonPink, StarSkyBlue))
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(logoScale.value)
                    .testTag("splash_academy_logo")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                        .clip(RoundedCornerShape(22.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.jyoti_academy_logo),
                        contentDescription = "Jyoti Tuition Academy — Brighter Learning, Better Tomorrow",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "JYOTI SPARKS",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Black,
                color = FlameGoldLight,
                letterSpacing = 2.5.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFB8C7DE),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Funky glowing gradient loading bar
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.76f)
                    .height(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF15233D))
                    .border(1.2.dp, Color(0xFF273859), RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(progress.value.coerceIn(0.06f, 1f))
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                listOf(NeonPink, NeonPurple, StarSkyBlue, NeonCyan, FlameGold)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF12213B),
                border = BorderStroke(1.dp, FlameGold.copy(alpha = 0.45f))
            ) {
                Text(
                    text = "★ 5.0 Singur  ·  Class 1 – 8",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = FlameGoldLight,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
        }
    }
}
