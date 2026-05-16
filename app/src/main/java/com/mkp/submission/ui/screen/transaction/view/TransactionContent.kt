package com.mkp.submission.ui.screen.transaction.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mkp.component.R
import com.mkp.component.pullrefresh.PullRefresh
import com.mkp.component.scafold.Scaffold
import com.mkp.component.topbar.TopBar
import com.mkp.submission.ui.screen.transaction.model.TransactionCallback
import com.mkp.submission.ui.screen.transaction.uistate.TransactionUiState
import com.mkp.submission.ui.screen.transaction.view.listsection.TransactionListSection

@Composable
fun TransactionContent(
    uiState: TransactionUiState,
    cb: TransactionCallback,
) {
    Scaffold(
        topBar = {
            TopBar(
                onSearch = cb.onSearch,
                title = stringResource(R.string.label_transaction),
                showSearchButton = true,
                onClickMenu = { menu ->

                },
            )
        }
    ) {
        PullRefresh(
            isRefreshing = uiState.isLoading,
            onRefresh = cb.onRefresh
        ) {
            TransactionListSection(
                isLoading = uiState.isLoading,
                data = uiState.listTransaction
            )
        }
    }
}