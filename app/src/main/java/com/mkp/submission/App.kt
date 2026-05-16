package com.mkp.submission

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.mkp.component.local.LocalStyle
import com.mkp.component.local.LocalTheme
import com.mkp.component.theme.AppTheme
import com.mkp.component.theme.Style
import com.mkp.component.theme.Theme
import com.mkp.component.theme.isCompact
import com.mkp.submission.nav.NavHost

@Composable
fun App() {
    CompositionLocalProvider(
        LocalTheme provides Theme(isSystemInDarkTheme()),
        LocalStyle provides Style(isCompact)
    ) {
        AppTheme {
            NavHost()
        }
    }

}