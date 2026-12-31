package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val WarmKidsDarkColorScheme = darkColorScheme(
    primary = FlameGold,
    onPrimary = Color(0xFF141005),
    primaryContainer = StarBackdropMid,
    onPrimaryContainer = FlameGoldLight,
    secondary = NeonCyan,
    onSecondary = Color(0xFF041C2B),
    secondaryContainer = ScienceTealContainer,
    onSecondaryContainer = ScienceTealLight,
    tertiary = NeonPurple,
    onTertiary = Color(0xFF190A33),
    tertiaryContainer = MathPurpleContainer,
    onTertiaryContainer = StarIceWhite,
    background = SurfaceDark,
    onBackground = TextPrimaryDark,
    surface = CardDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = CardDarkElevated,
    onSurfaceVariant = TextSecondaryDark,
    outline = DarkBorderColor,
    outlineVariant = Color(0xFF1E2D4A),
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRedContainer,
    onErrorContainer = Color(0xFFFFCBD4)
)

private val FunkyShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

@Composable
fun JyotiSparksTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = WarmKidsDarkColorScheme,
        typography = Typography,
        shapes = FunkyShapes,
        content = content
    )
}
