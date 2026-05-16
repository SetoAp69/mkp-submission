package com.mkp.submission.ui.screen.login.uistate

import com.mkp.submission.ui.screen.login.model.LoginForm

data class LoginUiState(
    val isLoadingOverlay: Boolean = false,
    val loginForm: LoginForm = LoginForm(),
    val loginState: Boolean? = null,
)
