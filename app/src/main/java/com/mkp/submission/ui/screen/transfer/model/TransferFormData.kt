package com.mkp.submission.ui.screen.transfer.model

import com.mkp.data.model.TransferRecipient

data class TransferFormData(
    val recipient: TransferRecipient? = null,
    val amount: Long? = null,
    val recipientError: String? = null,
    val amountError: String? = null,
) {
    fun isValid() = listOf(recipientError, amountError).all { it == null }
}

