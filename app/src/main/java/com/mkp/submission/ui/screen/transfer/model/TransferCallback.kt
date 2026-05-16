package com.mkp.submission.ui.screen.transfer.model

data class TransferCallback(
    val onUpdateFormData: (TransferFormData) -> Unit = {},
    val onTransferClicked: (TransferFormData) -> Unit = {},
    val onResetState: () -> Unit = {},
)
