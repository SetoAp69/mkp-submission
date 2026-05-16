package com.mkp.submission.ui.screen.home.model

data class HomeCallback(
    val onRefresh: () -> Unit = {},
    val onChangeCard: (String) -> Unit = {},
)
