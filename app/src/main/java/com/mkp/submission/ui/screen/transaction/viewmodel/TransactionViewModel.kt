package com.mkp.submission.ui.screen.transaction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkp.data.source.Dummy
import com.mkp.submission.ui.screen.transaction.model.TransactionCallback
import com.mkp.submission.ui.screen.transaction.uistate.TransactionUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TransactionViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow(TransactionUiState())
    val uiState = _uiState.asStateFlow()

    fun init() {
        fetchData()
    }

    fun getCallback() = TransactionCallback(
        onRefresh = ::fetchData,
        onSearch = ::search
    )

    private fun fetchData() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            delay(500L)
            _uiState.update { it.copy(isLoading = false, listTransaction = Dummy.transactions) }
        }
    }

    private fun search(searchQuery: String) {
        _uiState.update { it.copy(searchQuery = searchQuery) }
        fetchData()
    }
}