package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.NeonPink
import com.example.ui.theme.StarBackdropDeep
import com.example.ui.theme.StarBackdropLight
import com.example.ui.theme.StarBackdropMid
import com.example.ui.theme.StarEyeGlow
import com.example.ui.theme.StarIceWhite
import com.example.ui.theme.StarLightBlue
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class SparkyMood {
    HAPPY,
    THINKING,
    CELEBRATING,
    OOPS_TRY_AGAIN,
    WINKING
}

/**
 * Main App Ambassador: Sparky — Golden Graduation-Cap Star ⭐🎓
 * Inspired directly by the user's reference icon: plump golden-yellow star,
 * colorful purple-pink-gold graduation cap with a swinging tassel, big glowing
 * sparkling eyes, rosy pink cheeks, cheerful open smile, and rainbow sparkles.
 */
@Composable
fun SparkyStarCanvas(
    mood: SparkyMood = SparkyMood.HAPPY,
    size: Dp = 88.dp,
    modifier: Modifier = Modifier,
    showBackdropGlow: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val infiniteTransition = rememberInfiniteTransition(label = "sparky_grad_anim")

    // Playful floating bob
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparky_float"
    )

    // Friendly tilt wiggle
    val wiggleAngle by infiniteTransition.animateFloat(
        initialValue = -4.5f,
        targetValue = 4.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparky_wiggle"
    )

    // Swinging tassel motion
    val tasselSwing by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparky_tassel"
    )

    // Glowing eye & golden aura breathing pulse
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(980, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparky_glow"
    )

    // Twinkling mini stars
    val twinkleAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(760, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparky_twinkle"
    )

    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(size)
            .offset { IntOffset(0, floatOffset.toInt()) }
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick
                    )
                } else Modifier
            )
            .testTag("sparky_mascot"),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .size(size)
                .rotate(wiggleAngle)
        ) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h * 0.56f // slightly lower to make room for the graduation cap!
            val outerRadius = w * 0.39f
            val innerRadius = outerRadius * 0.56f

            // Helper: 4-point twinkling sparkle
            fun drawMiniSparkle(px: Float, py: Float, r: Float, color: Color) {
                val p = Path().apply {
                    moveTo(px, py - r)
                    quadraticTo(px, py, px + r, py)
                    quadraticTo(px, py, px, py + r)
                    quadraticTo(px, py, px - r, py)
                    quadraticTo(px, py, px, py - r)
                    close()
                }
                drawPath(p, color = color)
            }

            // 1. Soft Joyful Golden & Rainbow Aura Backdrop
            if (showBackdropGlow) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFF8C2).copy(alpha = 0.52f),
                            FlameGold.copy(alpha = 0.30f),
                            Color(0xFFFF7EB3).copy(alpha = 0.14f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = w * 0.50f * glowPulse.coerceAtMost(1.06f)
                    ),
                    radius = w * 0.50f * glowPulse.coerceAtMost(1.06f),
                    center = Offset(cx, cy)
                )

                // Soft pastel rainbow halo arc behind Sparky (echoes the reference icon!)
                drawArc(
                    brush = Brush.horizontalGradient(
                        listOf(
                            Color(0xFFFF7AA8).copy(alpha = 0.42f),
                            FlameGold.copy(alpha = 0.45f),
                            Color(0xFF6EF2B6).copy(alpha = 0.40f),
                            StarLightBlue.copy(alpha = 0.45f)
                        )
                    ),
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(w * 0.08f, h * 0.24f),
                    size = Size(w * 0.84f, h * 0.72f),
                    style = Stroke(width = w * 0.045f, cap = StrokeCap.Round)
                )
            }

            // 2. Orbiting sparkles & colorful floating dots
            drawMiniSparkle(w * 0.12f, h * 0.34f, w * 0.058f * glowPulse.coerceAtMost(1.08f), Color(0xFFFFF8C2).copy(alpha = twinkleAlpha))
            drawMiniSparkle(w * 0.88f, h * 0.32f, w * 0.052f, StarLightBlue.copy(alpha = 1.25f - twinkleAlpha.coerceAtLeast(0.35f)))
            drawMiniSparkle(w * 0.86f, h * 0.78f, w * 0.048f, FlameGold.copy(alpha = twinkleAlpha))
            drawCircle(Color(0xFFFF77A9).copy(alpha = twinkleAlpha * 0.9f), w * 0.022f, Offset(w * 0.14f, h * 0.76f))
            drawCircle(Color(0xFF6EE7FF).copy(alpha = 0.85f), w * 0.018f, Offset(w * 0.20f, h * 0.20f))

            // 3. Cute Chubby Rounded 5-Point GOLDEN Star Body
            val points = 5
            val step = PI / points
            var angle = -PI / 2.0
            val vertices = ArrayList<Offset>(points * 2)
            for (i in 0 until (2 * points)) {
                val r = if (i % 2 == 0) outerRadius else innerRadius
                vertices.add(
                    Offset(
                        (cx + r * cos(angle)).toFloat(),
                        (cy + r * sin(angle)).toFloat()
                    )
                )
                angle += step
            }
            val starPath = Path()
            val n = vertices.size
            val firstMid = Offset(
                (vertices[n - 1].x + vertices[0].x) / 2f,
                (vertices[n - 1].y + vertices[0].y) / 2f
            )
            starPath.moveTo(firstMid.x, firstMid.y)
            for (i in 0 until n) {
                val curr = vertices[i]
                val next = vertices[(i + 1) % n]
                val mid = Offset((curr.x + next.x) / 2f, (curr.y + next.y) / 2f)
                starPath.quadraticTo(curr.x, curr.y, mid.x, mid.y)
            }
            starPath.close()

            // Outer warm glowing golden rim
            drawPath(
                path = starPath,
                color = Color(0xFFFFEA8A).copy(alpha = 0.65f),
                style = Stroke(width = w * 0.068f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Sunlit golden star gradient fill
            val bodyColors = when (mood) {
                SparkyMood.CELEBRATING -> listOf(
                    Color(0xFFFFFBE0),
                    Color(0xFFFFE55C),
                    Color(0xFFFFBD2E),
                    Color(0xFFFF8C24)
                )
                SparkyMood.OOPS_TRY_AGAIN -> listOf(
                    Color(0xFFFFF3CC),
                    Color(0xFFFFCF70),
                    Color(0xFFFFA24C),
                    Color(0xFFFF7A3D)
                )
                else -> listOf(
                    Color(0xFFFFF8B8),
                    Color(0xFFFFDD45),
                    Color(0xFFFFB71F),
                    Color(0xFFFF9214)
                )
            }
            drawPath(
                path = starPath,
                brush = Brush.verticalGradient(
                    colors = bodyColors,
                    startY = cy - outerRadius,
                    endY = cy + outerRadius
                )
            )

            // Glossy soft 3D highlight on upper star belly
            drawOval(
                color = Color.White.copy(alpha = 0.44f),
                topLeft = Offset(cx - w * 0.14f, cy - outerRadius * 0.56f),
                size = Size(w * 0.28f, h * 0.10f)
            )

            // Crisp warm-amber cartoon outline
            drawPath(
                path = starPath,
                color = Color(0xFF7A3800),
                style = Stroke(width = w * 0.028f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // 4. Rosy Pink Cartoon Cheeks
            val eyeY = cy - h * 0.03f
            val eyeSpacing = w * 0.115f
            val eyeRadius = w * 0.064f
            drawCircle(
                color = Color(0xFFFF5E99).copy(alpha = 0.55f),
                radius = w * 0.052f,
                center = Offset(cx - eyeSpacing * 1.5f, eyeY + h * 0.09f)
            )
            drawCircle(
                color = Color(0xFFFF5E99).copy(alpha = 0.55f),
                radius = w * 0.052f,
                center = Offset(cx + eyeSpacing * 1.5f, eyeY + h * 0.09f)
            )

            // Helper: Big Sparkling Glowing Eyes (warm golden-cyan shimmer!)
            fun drawGlowingEye(ex: Float, ey: Float, r: Float, lookUp: Boolean = false) {
                val glowR = r * 1.62f * glowPulse.coerceAtMost(1.08f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.88f),
                            StarEyeGlow.copy(alpha = 0.58f),
                            Color.Transparent
                        ),
                        center = Offset(ex, ey),
                        radius = glowR
                    ),
                    radius = glowR,
                    center = Offset(ex, ey)
                )
                val shiftY = if (lookUp) -r * 0.22f else 0f
                // Deep espresso-plum outer eye
                drawCircle(Color(0xFF28132B), r, Offset(ex, ey + shiftY))
                // Subtle glowing lower iris arc
                drawCircle(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF3E1C4A), Color(0xFF2FA8FF), StarEyeGlow),
                        startY = ey - r + shiftY,
                        endY = ey + r + shiftY
                    ),
                    radius = r * 0.72f,
                    center = Offset(ex, ey + r * 0.08f + shiftY)
                )
                // Inner dark pupil
                drawCircle(Color(0xFF1F0F24), r * 0.44f, Offset(ex, ey - r * 0.05f + shiftY))
                // Big glossy white starlight catchlight
                drawCircle(Color.White, r * 0.34f, Offset(ex - r * 0.26f, ey - r * 0.28f + shiftY))
                drawCircle(StarIceWhite, r * 0.16f, Offset(ex + r * 0.28f, ey + r * 0.24f + shiftY))
                // Crisp luminous rim
                drawCircle(
                    color = Color(0xFFFFF8D6).copy(alpha = 0.85f),
                    radius = r,
                    center = Offset(ex, ey + shiftY),
                    style = Stroke(width = w * 0.012f)
                )
            }

            // 5. Eyes per Mood
            when (mood) {
                SparkyMood.WINKING -> {
                    drawGlowingEye(cx - eyeSpacing, eyeY, eyeRadius)
                    val wink = Path().apply {
                        moveTo(cx + eyeSpacing - eyeRadius, eyeY + eyeRadius * 0.1f)
                        quadraticTo(cx + eyeSpacing, eyeY - eyeRadius * 1.1f, cx + eyeSpacing + eyeRadius, eyeY + eyeRadius * 0.1f)
                    }
                    drawPath(wink, Color(0xFF3A1600), style = Stroke(w * 0.036f, cap = StrokeCap.Round))
                }
                SparkyMood.THINKING -> {
                    drawGlowingEye(cx - eyeSpacing, eyeY, eyeRadius, lookUp = true)
                    drawGlowingEye(cx + eyeSpacing, eyeY, eyeRadius, lookUp = true)
                }
                SparkyMood.CELEBRATING -> {
                    drawGlowingEye(cx - eyeSpacing, eyeY, eyeRadius * 1.05f)
                    drawGlowingEye(cx + eyeSpacing, eyeY, eyeRadius * 1.05f)
                    drawMiniSparkle(cx - eyeSpacing, eyeY - eyeRadius * 1.48f, w * 0.038f, StarIceWhite)
                    drawMiniSparkle(cx + eyeSpacing, eyeY - eyeRadius * 1.48f, w * 0.038f, StarIceWhite)
                }
                SparkyMood.OOPS_TRY_AGAIN -> {
                    drawGlowingEye(cx - eyeSpacing, eyeY, eyeRadius * 1.1f)
                    drawGlowingEye(cx + eyeSpacing, eyeY, eyeRadius * 1.1f)
                }
                else -> {
                    drawGlowingEye(cx - eyeSpacing, eyeY, eyeRadius)
                    drawGlowingEye(cx + eyeSpacing, eyeY, eyeRadius)
                }
            }

            // 6. Joyful Laughing/Smiling Mouth (matches the reference star's big cute grin!)
            val mouthY = cy + h * 0.085f
            when (mood) {
                SparkyMood.OOPS_TRY_AGAIN -> {
                    drawCircle(Color(0xFFD93B68), w * 0.034f, Offset(cx, mouthY + h * 0.015f))
                    drawCircle(Color(0xFF5A2200), w * 0.034f, Offset(cx, mouthY + h * 0.015f), style = Stroke(w * 0.02f))
                }
                SparkyMood.THINKING -> {
                    val wave = Path().apply {
                        moveTo(cx - w * 0.06f, mouthY + h * 0.01f)
                        quadraticTo(cx, mouthY - h * 0.022f, cx + w * 0.06f, mouthY + h * 0.01f)
                    }
                    drawPath(wave, Color(0xFF5A2200), style = Stroke(w * 0.028f, cap = StrokeCap.Round))
                }
                else -> {
                    val smilePath = Path().apply {
                        moveTo(cx - w * 0.088f, mouthY - h * 0.008f)
                        quadraticTo(cx, mouthY + h * 0.11f, cx + w * 0.088f, mouthY - h * 0.008f)
                        close()
                    }
                    drawPath(smilePath, Color(0xFFD93B68))
                    // Little cute pink tongue accent
                    drawOval(
                        color = Color(0xFFFF88AA),
                        topLeft = Offset(cx - w * 0.044f, mouthY + h * 0.028f),
                        size = Size(w * 0.088f, h * 0.038f)
                    )
                    drawPath(
                        smilePath,
                        color = Color(0xFF5A2200),
                        style = Stroke(w * 0.022f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
            }

            // 7. Colorful Rainbow/Purple-Gold Graduation Cap perched playfully on Sparky!
            rotate(degrees = 10f, pivot = Offset(cx + w * 0.04f, cy - outerRadius * 0.80f)) {
                val capCenterX = cx + w * 0.03f
                val capTopY = cy - outerRadius * 1.12f
                val capMidY = cy - outerRadius * 0.90f
                val capBotY = cy - outerRadius * 0.68f
                val capHalfW = w * 0.25f

                // Skull base under mortarboard
                val basePath = Path().apply {
                    moveTo(capCenterX - capHalfW * 0.56f, capMidY)
                    lineTo(capCenterX - capHalfW * 0.52f, capBotY + h * 0.055f)
                    quadraticTo(capCenterX, capBotY + h * 0.115f, capCenterX + capHalfW * 0.52f, capBotY + h * 0.055f)
                    lineTo(capCenterX + capHalfW * 0.56f, capMidY)
                    close()
                }
                drawPath(
                    basePath,
                    brush = Brush.horizontalGradient(
                        listOf(Color(0xFF6D28D9), Color(0xFFC026D3), Color(0xFF8B5CF6))
                    )
                )
                drawPath(
                    basePath,
                    color = Color(0xFF31115B),
                    style = Stroke(w * 0.022f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )

                // Golden band stripe around base
                val bandPath = Path().apply {
                    moveTo(capCenterX - capHalfW * 0.52f, capBotY + h * 0.02f)
                    quadraticTo(capCenterX, capBotY + h * 0.075f, capCenterX + capHalfW * 0.52f, capBotY + h * 0.02f)
                }
                drawPath(bandPath, FlameGold, style = Stroke(w * 0.026f, cap = StrokeCap.Round))

                // Diamond Mortarboard Top
                val boardPath = Path().apply {
                    moveTo(capCenterX, capTopY)
                    lineTo(capCenterX + capHalfW, capMidY)
                    lineTo(capCenterX, capBotY + h * 0.015f)
                    lineTo(capCenterX - capHalfW, capMidY)
                    close()
                }
                drawPath(
                    boardPath,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF9333EA),
                            Color(0xFFEC4899),
                            Color(0xFF3B82F6),
                            Color(0xFFFFB703)
                        ),
                        start = Offset(capCenterX - capHalfW, capTopY),
                        end = Offset(capCenterX + capHalfW, capBotY)
                    )
                )
                drawPath(
                    boardPath,
                    color = Color(0xFFFFF2B2),
                    style = Stroke(w * 0.016f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
                drawPath(
                    boardPath,
                    color = Color(0xFF31115B),
                    style = Stroke(w * 0.024f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )

                // Golden top button
                drawCircle(FlameGold, w * 0.03f, Offset(capCenterX, capMidY - h * 0.005f))
                drawCircle(Color(0xFF5A2200), w * 0.03f, Offset(capCenterX, capMidY - h * 0.005f), style = Stroke(w * 0.012f))

                // Animated swinging golden tassel!
                rotate(degrees = tasselSwing, pivot = Offset(capCenterX + capHalfW * 0.88f, capMidY)) {
                    val tx = capCenterX + capHalfW * 0.88f
                    drawLine(
                        color = FlameGold,
                        start = Offset(capCenterX, capMidY - h * 0.005f),
                        end = Offset(tx, capMidY + h * 0.01f),
                        strokeWidth = w * 0.018f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = FlameGold,
                        start = Offset(tx, capMidY + h * 0.01f),
                        end = Offset(tx, capBotY + h * 0.13f),
                        strokeWidth = w * 0.022f,
                        cap = StrokeCap.Round
                    )
                    // Tassel pom-pom tuft
                    drawOval(
                        color = FlameOrange,
                        topLeft = Offset(tx - w * 0.03f, capBotY + h * 0.11f),
                        size = Size(w * 0.06f, h * 0.065f)
                    )
                    drawOval(
                        color = FlameGold,
                        topLeft = Offset(tx - w * 0.02f, capBotY + h * 0.115f),
                        size = Size(w * 0.04f, h * 0.05f)
                    )
                }
            }
        }
    }
}

/**
 * Cheerful Warm Cartoon Speech Bubble for Sparky
 */
@Composable
fun SparkySpeechBubble(
    message: String,
    modifier: Modifier = Modifier,
    speakerTitle: String = "Sparky ⭐"
) {
    Card(
        modifier = modifier.testTag("sparky_speech_bubble"),
        colors = CardDefaults.cardColors(
            containerColor = StarBackdropDeep.copy(alpha = 0.94f)
        ),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.5.dp, FlameGold.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(FlameGold, CircleShape)
                )
                Text(
                    text = speakerTitle,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = FlameGold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                lineHeight = 19.sp
            )
        }
    }
}

/**
 * Warm Ambassador Card with Golden Graduation-Cap Sparky & Speech Bubble
 */
@Composable
fun SparkyMascotCard(
    mood: SparkyMood = SparkyMood.HAPPY,
    message: String,
    starSize: Dp = 82.dp,
    modifier: Modifier = Modifier,
    onStarClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("sparky_mascot_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(
            2.dp,
            Brush.horizontalGradient(
                colors = listOf(FlameGold, NeonPink, StarLightBlue)
            )
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            StarBackdropLight,
                            StarBackdropMid,
                            StarBackdropDeep
                        )
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .padding(14.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SparkyStarCanvas(
                    mood = mood,
                    size = starSize,
                    onClick = onStarClick
                )

                SparkySpeechBubble(
                    message = message,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
