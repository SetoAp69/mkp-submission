package com.mkp.component.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import com.mkp.component.local.LocalTheme

data class Theme(
    val isDark: Boolean = false,
) {
    val primary = Color(0xFF6714E3)
    val secondary = if (isDark) Color(0xFF3B2E52) else Color(0xFFF3EFFF)
    val disabled = secondary.copy(0.3f)
    val danger = Color(0xFFFF2E2E)
    val warning = Color(0xFFFFB800)
    val success = Color(0xFF00C853)
    val textError = Color(0xFFFF2E2E)
    val textBody = if (isDark) Color(0xFFCCC3D8) else Color(0xFF4A4456)
    val textButtonPrimary = if (isDark) Color(0xFFEBDCFF) else Color(0xFF6714E3)
    val white = Color.White
    val container = if (isDark) Color.White.copy(0.1F) else Color(0xFF5859EF).copy(0.15F)
    val containerSelected = if (isDark) Color.White.copy(0.10F) else Color.Black.copy(0.10F)
    val border = if (isDark) Color(0xFFD1BCFF) else Color.Black.copy(0.1F)
    val background = Color(0xFF0B0121)
    //TextField
    val textFieldBorder = if (isDark) Color(0xFF47308D) else Color(0xFFD1BCFF)
    val textFieldContainer =  if(isDark) Color(0xFFFFFFFF).copy(0.1f) else  Color(0xFF47308D).copy(0.1f)
    val placeholder = Color(0xFF6B7280)
    val textFieldError = Color(0xFFFF2E2E)
    val textFieldDisabled = if (isDark) Color(0xFF8C71C1) else Color(0xFFA592C9)
    val textFieldFocusedContainer = textFieldContainer
    val textFieldContainerError = Color(0xFFFF2E2E).copy(0.05f).copy(0.05f)
    val textFieldContainerDisabled =
        if (isDark) Color(0xFF130729).copy(0.4f) else Color.Black.copy(0.1f)
    val textFieldBorderDisabled =
        if (isDark) Color(0xFF47308D).copy(0.4f) else Color(0xFFD1BCFF).copy(0.4f)
    val textFieldBorderError = Color(0xFFFF2E2E)
}

val theme @Composable get() = LocalTheme.current
val isCompact @Composable get() = LocalConfiguration.current.screenWidthDp < 600

@Composable
fun AppTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = getColorScheme(isDarkTheme),
        typography = appTypography()
    ) {
        content()
    }
}

private fun getColorScheme(isDark: Boolean): ColorScheme {
    val currentTheme = Theme(isDark)
    return if (isDark) {
        darkColorScheme(
            primary = currentTheme.primary,
            onPrimary = Color.White,
            primaryContainer = currentTheme.primary,
            onPrimaryContainer = currentTheme.primary,
            secondary = currentTheme.secondary,
            onSecondary = currentTheme.textButtonPrimary,
            secondaryContainer = currentTheme.secondary,
            onSecondaryContainer = currentTheme.secondary,
            background = currentTheme.background,
            onBackground = Color(0xFFFFFFFF),
            surface = Color.Black,
            onSurface = Color(0xFFFFFFFF),
            error = currentTheme.danger,
            onError = Color(0xFFE4686A)
        )
    } else {
        lightColorScheme(
            primary = currentTheme.primary,
            onPrimary = Color.White,
            primaryContainer = currentTheme.primary,
            onPrimaryContainer = currentTheme.primary,
            secondary = currentTheme.secondary,
            onSecondary = currentTheme.textButtonPrimary,
            secondaryContainer = currentTheme.secondary,
            onSecondaryContainer = currentTheme.secondary,
            background = Color.Transparent,
            onBackground = Color(0xFF000000),
            surface = Color.Transparent,
            onSurface = Color(0xFF000000),
            error = currentTheme.danger,
            onError = Color(0xFFE4686A)
        )
    }
}
