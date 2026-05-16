package com.mkp.component.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import java.text.DecimalFormat

@Composable
fun CurrencyText(
    amount: Long,
    showLabel: Boolean = true,
    textStyle: TextStyle = style.body,
    color: Color = theme.textBody,
) {
    val formatter = DecimalFormat("#,###")
    val label = if (showLabel) {
        if (amount > 0) "+" else "-"
    } else {
        ""
    }
    Text(
        color = color,
        style = textStyle,
        text = "${label}Rp. ${formatter.format(amount)}"
    )
}