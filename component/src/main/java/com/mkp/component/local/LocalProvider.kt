package com.mkp.component.local

import androidx.compose.runtime.compositionLocalOf
import com.mkp.component.theme.Style
import com.mkp.component.theme.Theme

val LocalTheme = compositionLocalOf<Theme> {
    error("LocalTheme not found")
}

val LocalStyle = compositionLocalOf<Style> {
    error("LocalStyle not found")
}