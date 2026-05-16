package com.mkp.data.model

data class Transaction(
    val title:String = "",
    val type: TransactionType = TransactionType.BILL,
    val date:String = "",
    val amount:Long = 0L,
    val isSuccess:Boolean = false,
)
