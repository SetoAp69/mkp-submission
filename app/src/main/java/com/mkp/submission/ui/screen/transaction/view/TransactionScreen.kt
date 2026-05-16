package com.mkp.submission.ui.screen.transaction.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mkp.submission.ui.screen.transaction.viewmodel.TransactionViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun TransactionScreen () {
    val viewModel : TransactionViewModel = koinViewModel()
    val cb = viewModel.getCallback()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(Unit) {
        viewModel.init()
    }

    TransactionContent(
        uiState = uiState,
        cb = cb
    )
}