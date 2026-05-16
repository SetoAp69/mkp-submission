package com.mkp.component.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mkp.component.R
import com.mkp.component.responsive.containerPadding
import com.mkp.component.snackbar.OnShowSnackbar
import com.mkp.component.snackbar.SnackbarHost
import com.mkp.component.theme.theme
import kotlinx.coroutines.launch

@Composable
fun PopupDialog(
    showDialog: Boolean,
    onDismissRequest: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(containerPadding),
    content: @Composable (OnShowSnackbar) -> Unit,
) {
    val properties = DialogProperties(
        dismissOnBackPress = true,
        dismissOnClickOutside = true,
        usePlatformDefaultWidth = false
    )
    val scope = rememberCoroutineScope()
    var isSuccess by remember { mutableStateOf(false) }

    if (showDialog) {
        val snackBarHostSate = remember { SnackbarHostState() }

        Dialog(
            onDismissRequest = { onDismissRequest(false) },
            properties = properties,
        ) {
            Box(contentAlignment = Alignment.Center) {
                SnackbarHost(
                    hostState = snackBarHostSate,
                    state = isSuccess,

                    )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .background(
                            color = theme.background,
                            shape = RoundedCornerShape(containerPadding)
                        )
                        .padding(contentPadding)
                        .then(modifier)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Icon(
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable {
                                    onDismissRequest(false)
                                }
                                .size(32.dp),
                            tint = theme.textFieldBorderDisabled,
                            painter = painterResource(R.drawable.ic_close_line_24),
                            contentDescription = null
                        )
                    }

                    content { message, success ->
                        isSuccess = success
                        scope.launch {
                            snackBarHostSate.showSnackbar(message = message)
                        }
                    }
                }
            }
        }

    }
}
