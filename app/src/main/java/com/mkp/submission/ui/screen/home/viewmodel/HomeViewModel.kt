package com.mkp.submission.ui.screen.home.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkp.data.source.Dummy
import com.mkp.submission.ui.screen.home.model.HomeCallback
import com.mkp.submission.ui.screen.home.uistate.HomeUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    val user = savedStateHandle["username"] ?: "-"

    fun init() {
        _uiState.update {
            it.copy(user = user)
        }
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(1500L)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    summary = Dummy.summary,
                    cardList = Dummy.cards,
                    recentTransaction = Dummy.transactions
                )
            }
        }
    }

    fun getCallback() = HomeCallback(
        onRefresh = ::fetchData,
        onChangeCard = {}
    )
}