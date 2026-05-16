package com.mkp.component.responsive

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mkp.component.theme.isCompact

val iconSize @Composable get() = if (isCompact) 20.dp else 22.dp
val containerPadding @Composable get() = if (isCompact) 12.dp else 16.dp
val itemGap4: Dp @Composable get() = if (isCompact) 4.dp else 6.dp
val itemGap8: Dp @Composable get() = if (isCompact) 8.dp else 12.dp

