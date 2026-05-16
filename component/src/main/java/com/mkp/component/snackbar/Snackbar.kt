package com.mkp.component.snackbar

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mkp.component.R
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.theme

@Composable
fun SnackbarHost(
    hostState: SnackbarHostState,
    state: Boolean,
) {
    SnackbarHost(
        hostState = hostState,
        modifier = Modifier.fillMaxWidth(),
        snackbar = { data ->
            Snackbar(
                snackbarData = data,
                state = state
            )
        }
    )
}

@Composable
fun Snackbar(
    snackbarData: SnackbarData,
    state: Boolean,
) {
    val containerColor: Color
    val contentColor: Color
    @DrawableRes val icon: Int

    if (state) {
        containerColor = theme.success.copy(0.3f)
        contentColor = theme.success
        icon = R.drawable.ic_check_circled_24
    } else {
        containerColor = theme.danger.copy(0.3f)
        contentColor = theme.danger
        icon = R.drawable.ic_warning_filled_24
    }

    val actionLabel = snackbarData.visuals.actionLabel
    val actionComposable: (@Composable () -> Unit)? =
        if (actionLabel != null) {
            @Composable {
                TextButton(
                    colors = ButtonDefaults.textButtonColors(contentColor),
                    onClick = { snackbarData.performAction() },
                    content = { Text(actionLabel) }
                )
            }
        } else {
            null
        }
    val dismissActionComposable: (@Composable () -> Unit)? = null

    Snackbar(
        modifier = Modifier.padding(12.dp),
        shape = RoundedCornerShape(12.dp),
        action = actionComposable,
        dismissAction = dismissActionComposable,
        containerColor = containerColor,
        contentColor = contentColor,
        actionContentColor = contentColor,
        content = {
            androidx.compose.foundation.layout.Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    modifier = Modifier
                        .size(if (isCompact) 42.dp else 48.dp)
                        .clip(CircleShape)
                        .padding(),
                    painter = painterResource(icon),
                    tint = theme.white,
                    contentDescription = null,
                )
                Text(snackbarData.visuals.message)
            }
        }
    )
}

@Composable
fun SnackbarStateHandler(
    state: Boolean?,
    onShowSnackbar: OnShowSnackbar,
    onDispose: () -> Unit,
    onSuccess: () -> Unit = {},
    onError: () -> Unit = {},
    errorMessage: String = "",
    successMessage: String = "",
) {
    DisposableEffect(state) {
        state?.let {
            val message = if (it) successMessage else errorMessage
            onShowSnackbar(message, it)
            if (it)
                onSuccess()
            else
                onError()
        }

        onDispose {
            onDispose()
        }
    }
}
typealias OnShowSnackbar = (String, Boolean) -> Unit
