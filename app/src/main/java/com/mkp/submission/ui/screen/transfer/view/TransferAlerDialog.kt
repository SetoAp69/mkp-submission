package com.mkp.submission.ui.screen.transfer.view

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mkp.component.dialog.AlertDialog
import com.mkp.component.responsive.itemGap4
import com.mkp.component.text.CurrencyText
import com.mkp.component.text.DateText
import com.mkp.component.theme.Severity
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.submission.R
import com.mkp.submission.ui.screen.transfer.model.TransferFormData
import java.time.LocalDateTime

@Composable
fun TransferAlertDialog(
    formData: TransferFormData,
    showDialog: Boolean,
    onSuccess: () -> Unit,
    onFailed: () -> Unit,
    onDismissRequest: (Boolean) -> Unit,
    state: Boolean,
) {
    val severity: Severity
    val title: String
    @DrawableRes val icon: Int

    if (state) {
        severity = Severity.SUCCESS
        title = stringResource(R.string.label_transfer_success)
        icon = com.mkp.component.R.drawable.ic_verified_fill_24
    } else {
        severity = Severity.DANGER
        title = stringResource(R.string.label_transfer_failed)
        icon = com.mkp.component.R.drawable.ic_close_fill_24
    }

    AlertDialog(
        showDialog = showDialog,
        onDismissRequest = onDismissRequest,
        title = title,
        icon = icon,
        severity = severity,
        isSingleButton = true,
        onClickConfirm = {
            if (state) {
                onSuccess()
            } else {
                onFailed()
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(itemGap4)
        ) {
            RowData(
                label = stringResource(R.string.label_amount)
            ) {
                CurrencyText(
                    amount = formData.amount ?: 0,
                    showLabel = false,
                    textStyle = style.body,
                    color = theme.textBody
                )
            }
            RowData(
                label = stringResource(R.string.label_to)
            ) {
                Text(
                    text = formData.recipient?.name ?: "-",
                    color = theme.textBody,
                    style = style.body
                )
            }
            RowData(
                label = stringResource(com.mkp.component.R.string.label_recipient_bank)
            ) {
                Text(
                    text = formData.recipient?.bankName ?: "-",
                    color = theme.textBody,
                    style = style.body
                )
            }
            RowData(
                label = stringResource(R.string.created_at)
            ) {
                DateText(LocalDateTime.now().toString())
            }
        }
    }
}

@Composable
fun RowData(
    label: String,
    content: @Composable () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(itemGap4)
    ) {
        Text(
            modifier = Modifier.width(120.dp),
            text = label,
            style = style.bodyTitle,
            color = theme.textBody
        )
        Text(
            text = ":",
            style = style.body,
            color = theme.textBody
        )
        content()
    }
}