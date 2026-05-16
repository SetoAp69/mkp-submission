package com.mkp.component.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mkp.component.R
import com.mkp.component.local.LocalStyle

data class Style(val isCompact: Boolean) {
    val body =
        if (isCompact) generateStyle(12, FontWeight.W500) else generateStyle(14, FontWeight.W500)
    val bodyTitle =
        if (isCompact) generateStyle(12, FontWeight.W600) else generateStyle(14, FontWeight.W600)
    val label =
        if (isCompact) generateStyle(14, FontWeight.W500) else generateStyle(16, FontWeight.W500)
    val heading =
        if (isCompact) generateStyle(40, FontWeight.W800) else generateStyle(42, FontWeight.W800)
    val heading2 =
        if (isCompact) generateStyle(24, FontWeight.W600) else generateStyle(26, FontWeight.W600)
    val button =
        if (isCompact) generateStyle(16, FontWeight.W500) else generateStyle(18, FontWeight.W500)
    val title =
        if (isCompact) generateStyle(24, FontWeight.W500) else generateStyle(26, FontWeight.W500)

    private fun generateStyle(fontSize: Int, weight: FontWeight): TextStyle {
        val height = when (fontSize) {
            in (0..15) -> 16
            in (16..24) -> 20
            else -> 24
        }

        return TextStyle(
            fontSize = fontSize.sp,
            fontWeight = weight,
            lineHeight = height.sp,
            letterSpacing = 0.5.sp,
        )
    }
}

val style @Composable get() = LocalStyle.current

val fontFamily
    @Composable get() = FontFamily(
        Font(R.font.plus_jakarta_sans),
        Font(R.font.plus_jakarta_sans_italic)
    )

@Composable
fun appTypography() = Typography().run {
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}