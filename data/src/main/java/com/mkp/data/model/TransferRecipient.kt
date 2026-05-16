package com.mkp.data.model

data class TransferRecipient(
    val id: String,
    val name: String,
    val bankName: String,
    val accountNumber: String,
    val initials: String
)