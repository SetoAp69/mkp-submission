package com.mkp.submission.ui.screen.transfer.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mkp.submission.ui.screen.transfer.viewmodel.TransferViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun TransferScreen(
    onNavigateUp: () -> Unit,
) {
    val viewModel: TransferViewModel = koinViewModel()
    val cb = viewModel.getCallback()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(Unit) {
        viewModel.init()
    }
    TransferContent(
        uiState = uiState,
        cb = cb,
        onNavigateUp = onNavigateUp
    )
}
