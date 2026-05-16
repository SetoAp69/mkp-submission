package com.mkp.submission.ui.screen.transfer.uistate

import com.mkp.data.model.TransferRecipient
import com.mkp.submission.ui.screen.transfer.model.TransferFormData

data class TransferUiState(
    val isLoadingOverlay: Boolean = false,
    val transferState: Boolean? = null,
    val recipients: List<TransferRecipient> = emptyList(),
    val formData:TransferFormData = TransferFormData()
)
