package com.mkp.submission.ui.screen.home.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mkp.submission.ui.screen.home.viewmodel.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    onNavigateTo: (String) -> Unit,
) {
    val viewModel: HomeViewModel = koinViewModel()
    val cb = viewModel.getCallback()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(Unit) {
        viewModel.init()
    }

    HomeContent(
        uiState = uiState,
        cb = cb,
        onNavigateTo = onNavigateTo
    )
}