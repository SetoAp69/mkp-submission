package com.mkp.component.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.mkp.component.R
import com.mkp.component.button.Button
import com.mkp.component.button.ButtonType
import com.mkp.component.responsive.containerPadding
import com.mkp.component.responsive.itemGap4
import com.mkp.component.rippple.CustomRipple
import com.mkp.component.textfield.TextError
import com.mkp.component.textfield.TextFieldTitle
import com.mkp.component.theme.Severity
import com.mkp.component.theme.style
import com.mkp.component.theme.theme

@Composable
fun <T> SingleSelector(
    value: T?,
    options: List<OptionData<T>>,
    onSelect: (T) -> Unit,
    title: String,
    placeholder: String = stringResource(R.string.label_select),
    isError: Boolean = false,
    errorMessage: String? = null,
) {
    val label = value?.let { v ->
        options.find { it.value == v }?.label
    } ?: placeholder

    var showBottomSheet by remember { mutableStateOf(false) }

    TextFieldTitle(
        title = title
    ) {
        Box {
            Button(
                text = label,
                severity = if (isError) Severity.DANGER else Severity.PRIMARY,
                buttonType = ButtonType.OUTLINE,
                onClick = { showBottomSheet = true },
            )
            SingleSelectorBottomSheet(
                showSheet = showBottomSheet,
                onDismissRequest = { showBottomSheet = it },
                title = title,
                value = value,
                options = options,
                onItemSelected = onSelect
            )
        }
        TextError(isError, errorMessage)
    }
}

@Composable
fun <T> SingleSelectorBottomSheet(
    showSheet: Boolean,
    onDismissRequest: (Boolean) -> Unit,
    title: String,
    value: T?,
    options: List<OptionData<T>>,
    onItemSelected: (T) -> Unit,
) {
    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                onDismissRequest(false)
            },
        ) {
            Column {
                Text(
                    text = title,
                    style = style.heading2,
                    color = theme.textBody,
                    modifier = Modifier.padding(containerPadding)
                )
            }
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(options) { option ->
                    SelectorItem(
                        isSelected = option.value == value,
                        option = option,
                        onClickItem = {
                            onItemSelected(it)
                            onDismissRequest(false)
                        }
                    )
                }
            }
            Button(
                text = stringResource(R.string.label_close),
                buttonType = ButtonType.OUTLINE,
                onClick = { onDismissRequest(false) }
            )
        }
    }
}

@Composable
fun <T> SelectorItem(
    isSelected: Boolean,
    option: OptionData<T>,
    onClickItem: (T) -> Unit,
) {
    val containerColor = if (isSelected) theme.containerSelected else Color.Transparent
    CustomRipple {
        Row(
            modifier = Modifier
                .background(containerColor)
                .padding(
                    vertical = itemGap4,
                    horizontal = containerPadding
                )
                .clickable {
                    onClickItem(option.value)
                },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = option.label,
                color = theme.textBody,
                style = style.label
            )
            Spacer(Modifier.weight(1f))
            RadioButton(
                selected = isSelected,
                onClick = {
                    onClickItem(option.value)
                }
            )
        }
    }
}