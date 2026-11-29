package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = NyonyaJadeLight,
    onPrimary = Color.White,
    primaryContainer = NyonyaJadeDark,
    onPrimaryContainer = NyonyaJadeContainer,
    secondary = LanternTerracottaLight,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF5A1D10),
    onSecondaryContainer = LanternContainer,
    tertiary = StraitsGoldLight,
    onTertiary = Color(0xFF281900),
    tertiaryContainer = Color(0xFF4F3400),
    onTertiaryContainer = StraitsGoldContainer,
    background = NightIndigo,
    onBackground = NightText,
    surface = NightSurface,
    onSurface = NightText,
    surfaceVariant = NightCard,
    onSurfaceVariant = NightMuted,
    outline = NightOutline,
    outlineVariant = Color(0xFF273837)
)

private val LightColorScheme = lightColorScheme(
    primary = NyonyaJade,
    onPrimary = Color.White,
    primaryContainer = NyonyaJadeContainer,
    onPrimaryContainer = OnNyonyaJadeContainer,
    secondary = LanternTerracotta,
    onSecondary = Color.White,
    secondaryContainer = LanternContainer,
    onSecondaryContainer = OnLanternContainer,
    tertiary = StraitsGold,
    onTertiary = Color.White,
    tertiaryContainer = StraitsGoldContainer,
    onTertiaryContainer = OnStraitsGoldContainer,
    background = PorcelainCream,
    onBackground = HeritageInk,
    surface = Color.White,
    onSurface = HeritageInk,
    surfaceVariant = SoftSand,
    onSurfaceVariant = HeritageMuted,
    surfaceContainerLow = SoftSand,
    surfaceContainerHigh = WarmSandHighest,
    outline = HeritageOutline,
    outlineVariant = Color(0xFFE6DFD3)
)

val PenangShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PenangHokkienTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = PenangShapes,
        content = content
    )
}
