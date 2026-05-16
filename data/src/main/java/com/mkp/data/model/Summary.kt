package com.mkp.data.model

data class Summary(
    val totalBalance: Long = 0L,
    val monthSpendingList: List<Pair<String, Double>> = emptyList(),
    val monthlySpendingTotal: Long = 0L,
    val growth:Double = 0.0,
)
