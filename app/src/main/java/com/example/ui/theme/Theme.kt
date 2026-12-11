package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val FastMailLightColorScheme = lightColorScheme(
    primary = AmberOrange,
    onPrimary = InkDark,
    primaryContainer = AmberTintBg,
    onPrimaryContainer = AmberActiveText,
    secondary = EmeraldGreen,
    onSecondary = SurfaceWhite,
    secondaryContainer = EmeraldBg,
    onSecondaryContainer = EmeraldDark,
    tertiary = HotmailOrange,
    onTertiary = SurfaceWhite,
    background = MintGradientStart,
    onBackground = InkDark,
    surface = SurfaceWhite,
    onSurface = InkDark,
    surfaceVariant = DividerLight,
    onSurfaceVariant = InkMuted,
    outline = SoftBorder,
    error = BadgeRed,
    onError = SurfaceWhite,
)

val FastMailShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
)

@Composable
fun FastMailShopTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = FastMailLightColorScheme,
        typography = FastMailTypography,
        shapes = FastMailShapes,
        content = content,
    )
}
