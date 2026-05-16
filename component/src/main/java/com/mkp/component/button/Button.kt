package com.mkp.component.button

import androidx.annotation.DrawableRes
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap4
import com.mkp.component.theme.Severity
import com.mkp.component.theme.style
import com.mkp.component.theme.theme

@Composable
fun Button(
    text: String,
    onClick: () -> Unit,
    severity: Severity = Severity.PRIMARY,
    buttonType: ButtonType = ButtonType.FILLED,
    @DrawableRes leadingIcon: Int? = null,
    @DrawableRes trailingIcon: Int? = null,
) {
    val borderWidth = when (buttonType) {
        ButtonType.FILLED -> 0.dp
        ButtonType.OUTLINE -> 1.dp
    }
    val buttonColors = getButtonColors(severity, buttonType)

    Button(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = borderWidth,
                color = theme.border,
                shape = RoundedCornerShape(50)
            )
            .height(56.dp),
        onClick = onClick,
        colors = getButtonColors(severity, buttonType)
    ) {
        leadingIcon?.let {
            Icon(
                modifier = Modifier.size(iconSize),
                painter = painterResource(id = it),
                contentDescription = null,
                tint = buttonColors.contentColor
            )
        }
        Spacer(itemGap4)
        Text(
            text = text,
            style = style.button
        )
        Spacer(itemGap4)
        trailingIcon?.let {
            Icon(
                modifier = Modifier.size(iconSize),
                painter = painterResource(id = it),
                contentDescription = null,
                tint = buttonColors.contentColor
            )
        }
    }
}

enum class ButtonType {
    FILLED, OUTLINE
}

@Composable
private fun getButtonColors(severity: Severity, buttonType: ButtonType): ButtonColors {
    val containerColor: Color
    val contentColor: Color

    when (buttonType) {
        ButtonType.FILLED -> {
            when (severity) {
                Severity.PRIMARY -> {
                    containerColor = theme.primary
                    contentColor = Color(0xFFEBDCFF)
                }

                Severity.SECONDARY -> {
                    containerColor = theme.secondary
                    contentColor = theme.textButtonPrimary
                }

                Severity.SUCCESS -> {
                    containerColor = theme.success
                    contentColor = Color(0xFFEBDCFF)
                }

                Severity.WARNING -> {
                    containerColor = theme.warning
                    contentColor = Color(0xFFEBDCFF)
                }

                Severity.DANGER -> {
                    containerColor = theme.danger
                    contentColor = Color(0xFFEBDCFF)
                }

                Severity.DISABLED -> {
                    containerColor = theme.disabled
                    contentColor = Color(0xFFEBDCFF)
                }
            }
        }

        ButtonType.OUTLINE -> {
            containerColor = Color.Transparent
            contentColor = when (severity) {
                Severity.PRIMARY -> theme.primary
                Severity.SECONDARY -> theme.secondary
                Severity.SUCCESS -> theme.success
                Severity.WARNING -> theme.warning
                Severity.DANGER -> theme.danger
                Severity.DISABLED -> theme.disabled
            }
        }
    }

    return ButtonColors(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = theme.disabled,
        disabledContentColor = theme.secondary
    )

}