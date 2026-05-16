package com.mkp.component.dialog

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.mkp.component.R
import com.mkp.component.button.Button
import com.mkp.component.button.ButtonType
import com.mkp.component.responsive.containerPadding
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap8
import com.mkp.component.theme.Severity
import com.mkp.component.theme.style
import com.mkp.component.theme.theme

@Composable
fun AlertDialog(
    title: String,
    @DrawableRes icon: Int,
    showDialog: Boolean,
    onDismissRequest: (Boolean) -> Unit,
    severity: Severity = Severity.PRIMARY,
    isSingleButton: Boolean = false,
    textBtnConfirm: String = stringResource(R.string.label_confirm),
    textBtnCancel: String = stringResource(R.string.label_cancel),
    onClickConfirm: () -> Unit = {},
    onClickCancel: () -> Unit = {},
    content: @Composable () -> Unit,
) {
    if (showDialog) {
        BasicAlertDialog(
            onDismissRequest = { onDismissRequest(false) },
            modifier = Modifier
                .background(color = theme.background, shape = RoundedCornerShape(containerPadding))
                .width(300.dp),
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true,
                usePlatformDefaultWidth = true
            )
        ) {
            Column(
                modifier = Modifier.padding(containerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(containerPadding)
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(iconSize * 2),
                    tint = getContentColor(severity)
                )
                Text(
                    text = title,
                    style = style.heading2,
                    color = theme.textBody
                )
                content()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(itemGap8)
                ) {
                    if (!isSingleButton) {
                        Box(Modifier.weight(1f)) {
                            Button(
                                text = textBtnCancel,
                                buttonType = ButtonType.OUTLINE,
                                onClick = onClickCancel,
                                severity = severity
                            )
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        Button(
                            text = textBtnConfirm,
                            buttonType = ButtonType.FILLED,
                            onClick = {
                                onClickConfirm()
                                onDismissRequest(false)
                            },
                            severity = severity
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun getContentColor(severity: Severity) =
    when (severity) {
        Severity.PRIMARY -> theme.primary
        Severity.SECONDARY -> theme.secondary
        Severity.SUCCESS -> theme.success
        Severity.WARNING -> theme.warning
        Severity.DANGER -> theme.danger
        Severity.DISABLED -> theme.disabled
    }