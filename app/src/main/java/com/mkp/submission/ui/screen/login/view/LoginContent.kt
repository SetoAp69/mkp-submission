package com.mkp.submission.ui.screen.login.view

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mkp.component.button.Button
import com.mkp.component.card.Card
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.containerPadding
import com.mkp.component.responsive.itemGap8
import com.mkp.component.scafold.Scaffold
import com.mkp.component.snackbar.OnShowSnackbar
import com.mkp.component.snackbar.SnackbarStateHandler
import com.mkp.component.textfield.PasswordTextField
import com.mkp.component.textfield.TextField
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.submission.R
import com.mkp.submission.nav.NavigationRoute
import com.mkp.submission.ui.screen.login.model.LoginCallback
import com.mkp.submission.ui.screen.login.model.LoginForm
import com.mkp.submission.ui.screen.login.uistate.LoginUiState

@Composable
fun LoginContent(
    uiState: LoginUiState,
    cb: LoginCallback,
    onShowSnackbar: OnShowSnackbar,
    onNavigateTo: (String) -> Unit,
) {
    SnackbarStateHandler(
        state = uiState.loginState,
        onShowSnackbar = onShowSnackbar,
        onSuccess = { onNavigateTo(NavigationRoute.HomeScreen.route) },
        onDispose = cb.onResetSnackBarState,
        errorMessage = stringResource(R.string.msg_login_failed),
        successMessage = stringResource(R.string.msg_login_success)
    )
    Scaffold(
        isLoadingOverlay = uiState.isLoadingOverlay
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(containerPadding*2)
            ,
            contentAlignment = Alignment.Center
        ) {
            LoginForm(
                formData = uiState.loginForm,
                cb = cb
            )
        }
    }
}

@Composable
fun LoginForm(
    formData: LoginForm,
    cb: LoginCallback,
) {
    val itemGap = if (isCompact) 24.dp else 32.dp
    Card {
        Column(
            modifier = Modifier
                .widthIn(max = if (isCompact) Dp.Unspecified else 440.dp),
            verticalArrangement = Arrangement.spacedBy(itemGap)
        ) {
            FormHeader()
            FormBody(formData, cb)
            FormFooter({}, {})
        }
    }
}

@Composable
fun FormBody(
    formData: LoginForm,
    cb: LoginCallback,
) {
    val itemGap = if (isCompact) 16.dp else 24.dp
    val context = LocalContext.current

    Column(
        verticalArrangement = Arrangement.spacedBy(itemGap),
        horizontalAlignment = Alignment.End
    ) {
        TextField(
            title = stringResource(R.string.label_username),
            value = formData.username,
            onValueChange = {
                cb.onUpdateForm(
                    formData.copy(
                        username = it,
                        usernameError = null
                    )
                )
            },
            isError = formData.usernameError != null,
            errorMessage = formData.usernameError,
            placeholder = stringResource(R.string.ph_username),
            leadingIcon = com.mkp.component.R.drawable.ic_alternate_email_line_24
        )
        PasswordTextField(
            value = formData.password,
            onValueChange = { s ->
                val passwordError = if (s.isBlank()) null
                else formData.validatePassword(context)

                cb.onUpdateForm(
                    formData.copy(
                        password = s,
                        passwordError = passwordError
                    )
                )
            },
            isError = formData.passwordError!=null,
            errorMessage = formData.passwordError

        )
        Text(
            text = stringResource(R.string.label_forgot_access),
            style = style.body,
            color = theme.textButtonPrimary,
            modifier = Modifier.clickable {
                //Navigate to recovery screen
            }
        )
        Button(
            text = stringResource(R.string.label_login),
            onClick = { cb.onClickLogin(formData) }
        )
    }
}

@Composable
fun FormHeader() {
    Column(
        verticalArrangement = Arrangement.spacedBy(itemGap8),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = style.heading,
            color = theme.textBody
        )
        Text(
            text = stringResource(R.string.login_header_message),
            style = style.label,
            color = theme.textBody
        )
        Spacer(itemGap8)
    }
}


@Composable
private fun FormFooter(
    onClickFaceId: () -> Unit,
    onClickFingerPrint: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(itemGap8)
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = theme.textButtonPrimary.copy(0.5f)
        )
        Text(
            text = stringResource(R.string.label_biometri),
            style = style.label,
            color = theme.textButtonPrimary.copy(0.5f)
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = theme.textButtonPrimary.copy(0.5f)
        )
    }
    Row {
        Box(Modifier.weight(1f)) {
            CardButton(
                icon = com.mkp.component.R.drawable.ic_face_id_line_24,
                label = stringResource(R.string.label_face_id),
                onClick = { onClickFaceId() }
            )
        }
        Spacer(itemGap8)
        Box(Modifier.weight(1f)) {
            CardButton(
                icon = com.mkp.component.R.drawable.ic_finger_print_line_24,
                label = stringResource(R.string.label_fingerprint),
                onClick = { onClickFingerPrint() }
            )
        }
    }
}

@Composable
private fun CardButton(
    @DrawableRes icon: Int,
    label: String,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        containerColor = theme.container.copy(0.1f)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = label,
                modifier = Modifier.size(24.dp),
                tint = theme.textButtonPrimary
            )
            Spacer(itemGap8)
            Text(
                text = label,
                style = style.body,
                color = theme.textButtonPrimary
            )
        }
    }
}