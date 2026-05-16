package com.mkp.submission.ui.screen.home.uistate

import com.mkp.data.model.Card
import com.mkp.data.model.Transaction
import com.mkp.data.model.Summary

data class HomeUiState(
    val user:String = "User",
    val isLoading:Boolean = false,
    val isLoadingOverlay:Boolean = false,
    val summary:Summary = Summary(),
    val cardList: List<Card> = emptyList(),
    val recentTransaction:List<Transaction> = emptyList()
)
