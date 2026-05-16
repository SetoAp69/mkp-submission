package com.mkp.submission.ui.screen.transfer.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkp.data.source.Dummy
import com.mkp.submission.R
import com.mkp.submission.ui.screen.transfer.model.TransferCallback
import com.mkp.submission.ui.screen.transfer.model.TransferFormData
import com.mkp.submission.ui.screen.transfer.uistate.TransferUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TransferViewModel(
    val appContext: Context,
) : ViewModel() {
    private val _uiState = MutableStateFlow(TransferUiState())
    val uiState = _uiState.asStateFlow()

    fun getCallback() = TransferCallback(
        onUpdateFormData = ::updateFormData,
        onTransferClicked = ::submit,
        onResetState = ::resetState
    )

    fun init() {
        fetchRecipient()
    }

    fun fetchRecipient() {
        _uiState.update {
            it.copy(
                recipients = Dummy.recipients,
            )
        }
    }

    fun resetState() {
        _uiState.update { it.copy(transferState = null) }
    }

    fun updateFormData(data: TransferFormData) {
        _uiState.update { it.copy(formData = data) }
    }

    fun validate(data: TransferFormData): Boolean {
        var formData = data
        if (data.amount == null || data.amount == 0L) {
            formData = formData.copy(amountError = appContext.getString(R.string.msg_amount_error))
        }
        if (formData.recipient == null) {
            formData =
                formData.copy(recipientError = appContext.getString(R.string.msg_recipient_error))
        }
        _uiState.update {
            it.copy(formData = formData)
        }

        return formData.isValid()
    }

    fun submit(data: TransferFormData) {
        if (!validate(data)) return
        _uiState.update { it.copy(isLoadingOverlay = true) }
        viewModelScope.launch {
            delay(500L)
            _uiState.update {
                it.copy(
                    transferState = (0..1).random() == 1,
                    isLoadingOverlay = false
                )
            }
        }
    }
}
