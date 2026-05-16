package com.mkp.submission.ui.screen.transaction.model

data class TransactionCallback(
    val onRefresh: () -> Unit = {},
    val onSearch: (String) -> Unit = {},
)
