package com.mkp.component.checkbox

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.mkp.component.theme.theme

@Composable
fun CheckBox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckBoxDefaults.colors,
) {
    Checkbox(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        enabled = enabled,
        colors = colors,
    )
}


object CheckBoxDefaults {
    val colors
        @Composable
        get() = CheckboxColors(
            checkedCheckmarkColor = theme.textButtonPrimary,
            uncheckedCheckmarkColor = Color.Transparent,
            checkedBoxColor = theme.primary,
            uncheckedBoxColor = Color.Transparent,
            disabledCheckedBoxColor = theme.disabled,
            disabledUncheckedBoxColor = Color.Transparent,
            disabledIndeterminateBoxColor = theme.textFieldBorderDisabled,
            checkedBorderColor = theme.primary,
            uncheckedBorderColor = theme.primary,
            disabledBorderColor = theme.textFieldBorderDisabled,
            disabledUncheckedBorderColor = theme.textFieldContainerDisabled,
            disabledIndeterminateBorderColor = Color.Transparent
        )
}