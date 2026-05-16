package com.mkp.submission.ui.screen.transfer.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mkp.component.button.Button
import com.mkp.component.card.Card
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.containerPadding
import com.mkp.component.responsive.itemGap4
import com.mkp.component.responsive.itemGap8
import com.mkp.component.scafold.Scaffold
import com.mkp.component.textfield.TextError
import com.mkp.component.textfield.TextField
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.component.topbar.TopBar
import com.mkp.data.model.TransferRecipient
import com.mkp.submission.R
import com.mkp.submission.ui.screen.transfer.model.TransferCallback
import com.mkp.submission.ui.screen.transfer.model.TransferFormData
import com.mkp.submission.ui.screen.transfer.uistate.TransferUiState
import com.mkp.submission.ui.screen.transfer.view.listsection.RecipientListSection


@Composable
fun TransferContent(
    uiState: TransferUiState,
    cb: TransferCallback,
    onNavigateUp: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopBar(
                onBack = onNavigateUp,
                title = stringResource(com.mkp.component.R.string.label_transfer),
            )
        }
    ) {
        var showDialog by remember { mutableStateOf(false) }
        LaunchedEffect(uiState.transferState) {
            uiState.transferState?.let {
                showDialog = true
            }
        }
        TransferContent(uiState, cb)
        uiState.transferState?.let {
            TransferAlertDialog(
                formData = uiState.formData,
                showDialog = showDialog,
                onSuccess = onNavigateUp,
                onFailed = {
                    cb.onResetState()
                },
                onDismissRequest = {
                    showDialog = false
                    cb.onResetState()
                },
                state = it
            )
        }
    }
}

@Composable
fun TransferContent(
    uiState: TransferUiState,
    cb: TransferCallback,
) {
    if (isCompact) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(containerPadding)
        ) {
            RecipientListSection(
                onSelectRecipient = {
                    cb.onUpdateFormData(
                        uiState.formData.copy(recipient = it, recipientError = null)
                    )
                },
                recipientList = uiState.recipients,
                selectedRecipient = uiState.formData.recipient
            )
            Spacer(containerPadding)
            TransferForm(
                formData = uiState.formData,
                onUpdateFormData = cb.onUpdateFormData,
                onConfirm = cb.onTransferClicked
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(containerPadding)

        ) {
            RecipientListSection(
                onSelectRecipient = {
                    cb.onUpdateFormData(
                        uiState.formData.copy(recipient = it, recipientError = null)
                    )
                },
                recipientList = uiState.recipients,
                selectedRecipient = uiState.formData.recipient
            )
            Spacer(containerPadding)
            TransferForm(
                formData = uiState.formData,
                onUpdateFormData = cb.onUpdateFormData,
                onConfirm = cb.onTransferClicked
            )
        }
    }
}

@Composable
fun TransferForm(
    formData: TransferFormData,
    onUpdateFormData: (TransferFormData) -> Unit,
    onConfirm: (TransferFormData) -> Unit,
) {
    Card {
        Column(
            modifier = Modifier
                .widthIn(max = if (isCompact) Dp.Unspecified else 450.dp),
            verticalArrangement = Arrangement.spacedBy(containerPadding)
        ) {
            formData.recipient?.let {
                SelectedRecipient(it)
            }
            TextField(
                value = formData.amount?.toString() ?: "0",
                onValueChange = { value ->
                    onUpdateFormData(
                        formData.copy(
                            amount = value.toLongOrNull() ?: 0L,
                            amountError = null
                        )
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                title = stringResource(R.string.label_amount),
                isError = formData.amountError != null,
                errorMessage = formData.amountError
            )
            TextError(
                isError = formData.recipientError != null,
                errorMessage = formData.recipientError
            )
            Button(
                text = stringResource(com.mkp.component.R.string.label_confirm),
                onClick = {
                    onConfirm(formData)
                }
            )
        }

    }
}

@Composable
fun SelectedRecipient(
    recipient: TransferRecipient,
) {
    Card {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                painter = painterResource(com.mkp.component.R.drawable.ic_profile_fill_24),
                contentDescription = recipient.name,
                modifier = Modifier
                    .size(if (isCompact) 48.dp else 52.dp)
                    .clip(CircleShape)
                    .background(theme.secondary)
                    .padding(itemGap4),
                tint = theme.textButtonPrimary
            )
            Spacer(itemGap8)
            Column {
                Text(
                    text = recipient.name,
                    style = style.bodyTitle,
                    color = theme.textBody,
                )
                Spacer(itemGap4)
                Text(
                    text = recipient.bankName,
                    style = style.body,
                    color = theme.textBody,
                )
            }
        }
    }
}

