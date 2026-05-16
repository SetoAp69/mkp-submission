package com.mkp.submission.ui.screen.transfer.view.listsection

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.mkp.component.R
import com.mkp.component.button.Button
import com.mkp.component.card.Card
import com.mkp.component.dialog.PopupDialog
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap4
import com.mkp.component.responsive.itemGap8
import com.mkp.component.rippple.CustomRipple
import com.mkp.component.selector.OptionData
import com.mkp.component.selector.SingleSelector
import com.mkp.component.textfield.TextField
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.data.model.TransferRecipient
import com.mkp.data.source.Dummy


@Composable
fun RecipientListSection(
    onSelectRecipient: (TransferRecipient) -> Unit,
    recipientList: List<TransferRecipient>,
    selectedRecipient: TransferRecipient?,
) {
    Card {
        if (isCompact) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(itemGap4)
            ) {
                item {
                    AddRecipientItem(onSelectRecipient)
                }
                items(recipientList) { item ->
                    RecipientListItem(
                        data = item,
                        isSelected = item == selectedRecipient,
                        onClickItem = onSelectRecipient,
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(itemGap4)
            ) {
                item {
                    AddRecipientItem(onSelectRecipient)
                }
                items(recipientList) { item ->
                    RecipientListItem(
                        data = item,
                        isSelected = item == selectedRecipient,
                        onClickItem = onSelectRecipient,
                    )
                }
            }
        }
    }
}


@Composable
fun AddRecipientItem(
    onAddRecipient: (TransferRecipient) -> Unit,
) {
    var showForm by remember { mutableStateOf(false) }

    Box() {
        CustomRipple {
            if (isCompact) {
                Column(
                    modifier =
                        Modifier
                            .clip(RoundedCornerShape(itemGap8))
                            .clickable {
                                showForm = true
                            }
                            .padding(itemGap8),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add_line_24),
                        contentDescription = stringResource(R.string.label_add_recipient),
                        modifier = Modifier.size(iconSize*2),
                        tint = theme.textButtonPrimary
                    )
                    Text(
                        text = stringResource(R.string.label_add),
                        style = style.body,
                        color = theme.textBody
                    )
                }
            } else {
                Row(
                    modifier =
                        Modifier
                            .clip(RoundedCornerShape(itemGap8))
                            .clickable {
                                showForm = true
                            }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_profile_line_24),
                        contentDescription = stringResource(R.string.label_add_recipient),
                        modifier = Modifier.size(iconSize*2),
                        tint = theme.textButtonPrimary
                    )
                    Text(
                        text = stringResource(R.string.label_add_recipient),
                        style = style.body,
                        color = theme.textBody
                    )
                }
            }
        }
        AddRecipientForm(
            showForm = showForm,
            onAddRecipient = onAddRecipient,
            onDismissRequest = { showForm = it }
        )
    }
}

@Composable
fun RecipientListItem(
    data: TransferRecipient,
    isSelected: Boolean,
    onClickItem: (TransferRecipient) -> Unit,
) {
    val containerColor = if (isSelected) theme.containerSelected else Color.Transparent
    val label = data.initials
        .take(10)
        .apply {
            if (data.initials.length > 10) {
                plus("...")
            }
        }
    CustomRipple {
        if (isCompact) {
            Column(
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(itemGap8))
                        .background(containerColor)
                        .clickable {
                            onClickItem(data)
                        }
                        .padding(itemGap8),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_profile_line_24),
                    contentDescription = data.name,
                    modifier = Modifier.size(iconSize*2),
                    tint = theme.textButtonPrimary
                )
                Text(
                    text = label,
                    style = style.body,
                    color = theme.textBody
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(itemGap8))
                        .clickable {
                            onClickItem(data)
                        }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_profile_line_24),
                    contentDescription = data.name,
                    modifier = Modifier.size(iconSize*2),
                    tint = theme.textButtonPrimary
                )
                Text(
                    text = label,
                    style = style.body,
                    color = theme.textBody
                )
            }
        }
    }
}

@Composable
fun AddRecipientForm(
    showForm: Boolean,
    onAddRecipient: (TransferRecipient) -> Unit,
    onDismissRequest: (Boolean) -> Unit,
) {
    var accountNumber by remember { mutableStateOf("") }
    var bankName: String? by remember { mutableStateOf(null) }
    var accountNumberError: String? by remember { mutableStateOf(null) }
    var bankError: String? by remember { mutableStateOf(null) }
    val accountErrorMessage = stringResource(R.string.account_number_length_error)
    val bankErrorMessage = stringResource(R.string.bank_empty_error)

    val bankNameOptions = listOf(
        "BCA",
        "Mandiri",
        "BRI",
        "BNI"
    ).map { OptionData(it, it) }

    LaunchedEffect(showForm) {
        if (showForm) {
            accountNumber = ""
            bankName = null
            accountNumberError = null
            bankError = null
        }
    }
    PopupDialog(
        showDialog = showForm,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(itemGap8)
        ) {
            SingleSelector(
                value = bankName,
                options = bankNameOptions,
                onSelect = {
                    bankName = it
                    bankError = null
                },
                isError = bankError != null,
                errorMessage = bankError,
                title = stringResource(R.string.label_recipient_bank),
                placeholder = stringResource(R.string.label_select_bank)
            )
            TextField(
                value = accountNumber,
                onValueChange = {
                    accountNumber = it
                    accountNumberError = null
                },
                title = stringResource(R.string.label_account_number),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                isError = accountNumberError != null,
                errorMessage = accountNumberError
            )
            Button(
                text = stringResource(R.string.label_confirm),
                onClick = {
                    if (accountNumber.length < 10) {
                        accountNumberError = accountErrorMessage
                        return@Button
                    }
                    if (bankName == null) {
                        bankError = bankErrorMessage
                        return@Button
                    }
                    onAddRecipient(
                        Dummy.createRecipient(accountNumber, bankName!!)
                    )
                    onDismissRequest(false)
                }
            )
        }
    }
}

