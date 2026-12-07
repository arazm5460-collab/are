package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class AreBrandColors(
    val electricPurple: Color = ElectricPurple,
    val limeGreen: Color = LimeGreen,
    val deepPurple: Color = DeepPurple,
    val sunnyYellow: Color = SunnyYellow,
    val coralOrange: Color = CoralOrange,
    val skyBlue: Color = SkyBlue,
    val warmWhite: Color = WarmWhite,
    val gameCardSurface: Color,
    val gameCardElevated: Color,
    val bossSurface: Color,
    val successSurface: Color,
    val successCheckedSurface: Color,
    val xpTrack: Color
)

@Immutable
data class AreDimens(
    val screenPadding: Dp = 16.dp,
    val gridGap: Dp = 8.dp,
    val sectionGap: Dp = 16.dp,
    val cardPadding: Dp = 18.dp,
    val minTouchTarget: Dp = 48.dp,
    val cardCorner: Dp = 24.dp
)

private val DarkAreBrandColors = AreBrandColors(
    gameCardSurface = DeepPurpleCard,
    gameCardElevated = DeepPurpleElevated,
    bossSurface = BossSurfaceDark,
    successSurface = SuccessSurfaceDark,
    successCheckedSurface = SuccessCheckedDark,
    xpTrack = DeepPurpleDark.copy(alpha = 0.45f)
)

private val LightAreBrandColors = AreBrandColors(
    gameCardSurface = DeepPurpleCard,
    gameCardElevated = DeepPurple,
    bossSurface = BossSurfaceDark,
    successSurface = SuccessSurfaceDark,
    successCheckedSurface = SuccessCheckedDark,
    xpTrack = DeepPurpleDark.copy(alpha = 0.25f)
)

val LocalAreBrandColors = staticCompositionLocalOf { DarkAreBrandColors }
val LocalAreDimens = staticCompositionLocalOf { AreDimens() }

private val AreDarkColorScheme = darkColorScheme(
    primary = LimeGreen,
    onPrimary = DeepPurpleDark,
    primaryContainer = ElectricPurple,
    onPrimaryContainer = WarmWhite,
    secondary = ElectricPurple,
    onSecondary = WarmWhite,
    secondaryContainer = DeepPurpleElevated,
    onSecondaryContainer = WarmWhite,
    tertiary = SunnyYellow,
    onTertiary = DeepPurpleDark,
    tertiaryContainer = CoralOrange,
    onTertiaryContainer = WarmWhite,
    background = DeepPurpleDark,
    onBackground = WarmWhite,
    surface = DeepPurple,
    onSurface = WarmWhite,
    surfaceVariant = DeepPurpleCard,
    onSurfaceVariant = DarkTextMuted,
    outline = ElectricPurpleLight.copy(alpha = 0.4f),
    error = CoralOrange,
    onError = DeepPurpleDark
)

private val AreLightColorScheme = lightColorScheme(
    primary = ElectricPurple,
    onPrimary = WarmWhite,
    primaryContainer = LimeGreen,
    onPrimaryContainer = DeepPurpleDark,
    secondary = LimeGreenDark,
    onSecondary = WarmWhite,
    secondaryContainer = WarmSurfaceVariant,
    onSecondaryContainer = DeepPurple,
    tertiary = SunnyYellow,
    onTertiary = InkDark,
    tertiaryContainer = CoralOrange,
    onTertiaryContainer = WarmWhite,
    background = WarmWhite,
    onBackground = InkDark,
    surface = WarmSurface,
    onSurface = InkDark,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = InkMuted,
    outline = ElectricPurple.copy(alpha = 0.25f),
    error = CoralOrange,
    onError = WarmWhite
)

val AreShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

object AreThemeTokens {
    val colors: AreBrandColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAreBrandColors.current

    val dimens: AreDimens
        @Composable
        @ReadOnlyComposable
        get() = LocalAreDimens.current
}

@Composable
fun AreTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isPersian: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AreDarkColorScheme else AreLightColorScheme
    val brandColors = if (darkTheme) DarkAreBrandColors else LightAreBrandColors
    val typography = createAreTypography(isPersian = isPersian)

    CompositionLocalProvider(
        LocalAreBrandColors provides brandColors,
        LocalAreDimens provides AreDimens()
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = AreShapes,
            content = content
        )
    }
}
