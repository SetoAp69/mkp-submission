package com.mkp.submission.ui.screen.login.model

data class LoginCallback(
    val onUpdateForm: (LoginForm) -> Unit = {},
    val onClickLogin: (LoginForm) -> Unit = {},
    val onResetSnackBarState: () -> Unit = {},
)
