package com.mkp.component.textfield

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mkp.component.R
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap4
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import kotlinx.coroutines.delay

@Composable
fun PasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "",
    placeholder: String = stringResource(R.string.ph_password),
    titleStyle: TextStyle = style.label,
    isError: Boolean = false,
    errorMessage: String? = null,
    isEnable: Boolean = true,
    properties: TextFieldProperties = TextFieldDefault.properties,
) {
    var isShowPassword by remember { mutableStateOf(false) }
    val visualTransformation =
        if (isShowPassword) VisualTransformation.None else PasswordVisualTransformation()

    val iconColor = when {
        isError -> theme.textError
        !isEnable -> theme.textFieldDisabled
        else -> theme.textBody
    }

    BaseTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        title = title,
        placeholder = placeholder,
        errorMessage = errorMessage,
        titleStyle = titleStyle,
        isError = isError,
        isEnabled = isEnable,
        leadingContent = {
            Icon(
                painter = painterResource(R.drawable.ic_lock_line_24),
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(properties.iconSize)
            )
        },
        trailingContent = {
            Icon(
                painter = painterResource(
                    if (isShowPassword) R.drawable.ic_visibility_line_24
                    else R.drawable.ic_visibility_off_line_24
                ),
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(properties.iconSize)
                    .clickable() {
                        isShowPassword = !isShowPassword
                    }
            )
        },
        isSingleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Password,
            autoCorrectEnabled = false,
        ),
        visualTransformation = visualTransformation
    )
    LaunchedEffect(isShowPassword) {
        if (isShowPassword) {
            delay(5000L)
            isShowPassword = false
        }
    }
}

@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "",
    placeholder: String = "",
    titleStyle: TextStyle = style.label,
    isError: Boolean = false,
    errorMessage: String? = null,
    isEnabled: Boolean = true,
    @DrawableRes leadingIcon: Int? = null,
    @DrawableRes trailingIcon: Int? = null,
    isSingleLine: Boolean = false,
    properties: TextFieldProperties = TextFieldDefault.properties,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardAction: KeyboardActions = KeyboardActions.Default,
    interactionSource: InteractionSource? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    BaseTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        title = title,
        placeholder = placeholder,
        titleStyle = titleStyle,
        isError = isError,
        errorMessage = errorMessage,
        isEnabled = isEnabled,
        leadingContent = if (leadingIcon != null) {
            {
                Icon(
                    painter = painterResource(leadingIcon),
                    contentDescription = null,
                    tint = theme.textBody,
                    modifier = Modifier.size(properties.iconSize)
                )
            }
        } else null,
        trailingContent = if (trailingIcon != null) {
            {
                Icon(
                    painter = painterResource(trailingIcon),
                    contentDescription = null,
                    tint = theme.textBody,
                    modifier = Modifier.size(properties.iconSize)
                )
            }
        } else null,
        isSingleLine = isSingleLine,
        keyboardOptions = keyboardOptions,
        keyboardAction = keyboardAction,
        interactionSource = interactionSource,
        visualTransformation = visualTransformation,
        properties = properties
    )
}

@Composable
fun BaseTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "",
    placeholder: String = "",
    titleStyle: TextStyle = style.label,
    isError: Boolean = false,
    errorMessage: String? = null,
    isEnabled: Boolean = true,
    leadingContent: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
    isSingleLine: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardAction: KeyboardActions = KeyboardActions.Default,
    interactionSource: InteractionSource? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    properties: TextFieldProperties = TextFieldDefault.properties,
) {
    val interactionSource = interactionSource ?: remember { MutableInteractionSource() }
    val colors = TextFieldDefault.colors

    val textColor: Color
    val containerColor: Color
    val placeholderColor: Color

    when {
        isError -> {
            textColor = theme.textError
            containerColor = theme.textFieldContainerError
            placeholderColor = theme.textError
        }

        !isEnabled -> {
            textColor = theme.textFieldDisabled
            containerColor = theme.textFieldContainerDisabled
            placeholderColor = theme.textFieldDisabled
        }

        else -> {
            textColor = theme.textBody
            containerColor = theme.textFieldContainer
            placeholderColor = theme.placeholder
        }
    }

    TextFieldTitle(
        title = title,
        textStyle = titleStyle,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier
                .fillMaxWidth()
                .height(properties.height),
            enabled = isEnabled,
            readOnly = !isEnabled,
            textStyle = properties.textStyle.copy(color = textColor),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardAction,
            singleLine = isSingleLine,
            cursorBrush = SolidColor(theme.textBody),
            visualTransformation = visualTransformation,
            decorationBox = { innerTextField ->
                DecorationBox(
                    value = value,
                    innerTextField = {
                        Box(
                            modifier = Modifier.fillMaxHeight(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            innerTextField()
                        }
                    },
                    enabled = isEnabled,
                    singleLine = isSingleLine,
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    isError = isError,
                    placeholder = {
                        Box(
                            modifier = Modifier.fillMaxHeight(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = placeholder,
                                color = placeholderColor,
                                style = properties.textStyle
                            )
                        }
                    },
                    leadingIcon = leadingContent?.let {
                        {
                            Box(
                                modifier = Modifier.fillMaxHeight(),
                                contentAlignment = Alignment.Center
                            ) {
                                it()
                            }
                        }
                    },

                    trailingIcon = trailingContent?.let {
                        {
                            Box(
                                modifier = Modifier.fillMaxHeight(),
                                contentAlignment = Alignment.Center
                            ) {
                                it()
                            }
                        }
                    },
                    colors = colors,
                    contentPadding = properties.contentPadding,
                    container = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(
                                    shape = RoundedCornerShape(
                                        topStart = properties.radius,
                                        topEnd = properties.radius,
                                        bottomEnd = 0.dp,
                                        bottomStart = 0.dp
                                    )
                                )
                                .background(color = containerColor)
                        )
                    }
                )
            },
        )
        TextError(
            isError = isError,
            errorMessage = errorMessage
        )
    }
}

@Composable
fun TextFieldTitle(
    title: String,
    textStyle: TextStyle = style.label,
    color: Color = theme.textBody,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column {
        if (title.isNotBlank()) {
            Text(
                text = title,
                color = color,
                style = textStyle
            )
            Spacer(itemGap4)
        }
        content()
    }
}

object TextFieldDefault {
    val properties: TextFieldProperties
        @Composable get() =
            TextFieldProperties(
                height = if (isCompact) 56.dp else 64.dp,
                contentPadding =
                    if (isCompact) PaddingValues(16.dp, 12.dp)
                    else PaddingValues(20.dp, 16.dp),
                iconSize = iconSize,
                textStyle = style.body,
                radius = if (isCompact) 12.dp else 14.dp
            )

    val colors
        @Composable get() = TextFieldDefaults.colors().copy(
            focusedTextColor = theme.textBody,
            unfocusedTextColor = theme.textBody,
            disabledTextColor = theme.textFieldDisabled,
            errorTextColor = theme.textFieldError,
            focusedContainerColor = theme.textFieldFocusedContainer,
            unfocusedContainerColor = theme.textFieldContainer,
            disabledContainerColor = theme.textFieldContainerDisabled,
            errorContainerColor = theme.textFieldContainerError,
            cursorColor = theme.textBody,
            errorCursorColor = theme.textError,
            unfocusedIndicatorColor = theme.textFieldBorder,
            disabledIndicatorColor = theme.textFieldBorderDisabled,
            errorIndicatorColor = theme.textFieldBorderError,
        )

}

data class TextFieldProperties(
    val height: Dp,
    val contentPadding: PaddingValues,
    val iconSize: Dp,
    val textStyle: TextStyle,
    val radius: Dp,
)