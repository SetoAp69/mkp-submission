package com.mkp.component.textfield

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.itemGap4
import com.mkp.component.theme.style
import com.mkp.component.theme.theme

@Composable
fun ColumnScope.TextError(
    isError: Boolean,
    errorMessage: String?,
) {
    if (isError && errorMessage != null) {
        Spacer(itemGap4)
        Text(
            text = errorMessage,
            color = theme.danger,
            style = style.body
        )
    }
}