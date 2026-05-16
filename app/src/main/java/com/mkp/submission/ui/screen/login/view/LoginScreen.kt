package com.mkp.submission.ui.screen.login.view

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mkp.component.snackbar.OnShowSnackbar
import com.mkp.submission.ui.screen.login.viewmodel.LoginViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    onShowSnackbar: OnShowSnackbar,
    onNavigateTo: (String) -> Unit,
) {
    val viewModel: LoginViewModel = koinViewModel()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    val cb = viewModel.getCallback()

    LoginContent(
        uiState = uiState,
        cb = cb,
        onShowSnackbar = onShowSnackbar,
        onNavigateTo = onNavigateTo
    )
}
