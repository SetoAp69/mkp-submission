package com.mkp.component.responsive

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun RowScope.Spacer(
    gap: Dp,
) {
    Spacer(modifier = Modifier.padding(end = gap))
}

@Composable
fun ColumnScope.Spacer(gap: Dp) {
    Spacer(modifier = Modifier.padding(bottom = gap))
}

