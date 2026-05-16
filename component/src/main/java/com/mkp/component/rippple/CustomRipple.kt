package com.mkp.component.rippple

import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.RippleConfiguration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import com.mkp.component.theme.theme

@Composable
fun CustomRipple(
    color: Color = theme.primary,
    content: @Composable () -> Unit,
) {
    val rippleConfig = RippleConfiguration(
        color = color
    )

    CompositionLocalProvider(
        LocalRippleConfiguration provides rippleConfig
    ) {
        content()
    }
}