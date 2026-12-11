package com.example.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Ultra-clean Airy Canvas Background (Fresh & Clear)
val MintGradientStart = Color(0xFFF6F9FC)
val MintGradientEnd = Color(0xFFF1F6FA)

// Primary Amber Yellow Gradient (135deg: #FFC107 -> #FF9800)
val AmberLight = Color(0xFFFFC107)
val AmberOrange = Color(0xFFFF9800)
val AmberPressedStart = Color(0xFFFFB300)
val AmberPressedEnd = Color(0xFFFB8C00)
val AmberBorder = Color(0xFFF59E0B)
val AmberTintBg = Color(0xFFFFFBEB)
val AmberActiveText = Color(0xFFD97706)

// Obsidian Dark Contrast Surfaces (Hero & Admin Console)
val ObsidianDark = Color(0xFF0F172A)
val ObsidianCard = Color(0xFF1E293B)
val ObsidianBorder = Color(0xFF283548)

// Typography & Neutral Ink Colors
val InkDark = Color(0xFF111827)
val InkCharcoal = Color(0xFF1F2937)
val InkMuted = Color(0xFF6B7280)
val InkSubtle = Color(0xFF9CA3AF)

// Surfaces & Ultra-Subtle Hairlines
val SurfaceWhite = Color(0xFFFFFFFF)
val SoftBorder = Color(0xFFEBF0F5)
val DividerLight = Color(0xFFF3F6FA)
val LightPillBg = Color(0xFFF3F4F6)
val SearchBarBg = Color(0xFFF3F5F8)

// Semantic Status & Secondary Accents
val EmeraldGreen = Color(0xFF10B981)
val EmeraldBg = Color(0xFFDCFCE7)
val EmeraldDark = Color(0xFF059669)
val SpreadsheetGreen = Color(0xFF16A34A)
val BadgeRed = Color(0xFFEF4444)
val FlameOrange = Color(0xFFF97316)
val HotmailOrange = Color(0xFFF97316)
val OutlookBlue = Color(0xFF2563EB)
val DarkPillBg = Color(0xFF111827)

// Product Banner Light Gradient
val BannerWarmStart = Color(0xFFFFFBF4)
val BannerMintEnd = Color(0xFFF4F9FC)

fun amberPrimaryBrush(pressed: Boolean = false): Brush = Brush.linearGradient(
    colors = if (pressed) {
        listOf(AmberPressedStart, AmberPressedEnd)
    } else {
        listOf(AmberLight, AmberOrange)
    },
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
)

val mintBackgroundBrush: Brush = Brush.verticalGradient(
    colors = listOf(MintGradientStart, MintGradientEnd)
)

val obsidianHeroBrush: Brush = Brush.linearGradient(
    colors = listOf(ObsidianDark, ObsidianCard),
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
)

val bannerBackgroundBrush: Brush = Brush.linearGradient(
    colors = listOf(BannerWarmStart, SurfaceWhite, BannerMintEnd),
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
)
