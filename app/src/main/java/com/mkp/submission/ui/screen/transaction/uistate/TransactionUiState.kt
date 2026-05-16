package com.mkp.submission.ui.screen.transaction.uistate

import com.mkp.data.model.Transaction

data class TransactionUiState(
    val isLoading:Boolean  = false,
    val searchQuery:String = "",
    val listTransaction:List<Transaction> = emptyList()
)
