package com.mkp.submission.ui.screen.login.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mkp.submission.ui.screen.login.model.LoginCallback
import com.mkp.submission.ui.screen.login.model.LoginForm
import com.mkp.submission.ui.screen.login.uistate.LoginUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(private val appContext: Context) : ViewModel() {
    private var _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun getCallback() = LoginCallback(
        onUpdateForm = ::updateForm,
        onClickLogin = ::login,
        onResetSnackBarState = ::resetSnackBarState
    )

    private fun updateForm(loginForm: LoginForm) {
        _uiState.update { it.copy(loginForm = loginForm) }
    }

    private fun validateLoginForm(loginForm: LoginForm): Boolean {
        val validatedForm = loginForm.copy(
            usernameError = loginForm.validateUsername(context = appContext),
            passwordError = loginForm.validatePassword(context = appContext)
        )
        updateForm(validatedForm)
        return validatedForm.isValid()
    }

    private fun login(loginForm: LoginForm) {
        if (!validateLoginForm(loginForm)) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingOverlay = true) }
            delay(1500L)
            _uiState.update {
                it.copy(
                    isLoadingOverlay = false,
                    loginState = (0..1).random() == 1
                )
            }
        }
    }

    private fun resetSnackBarState() {
        _uiState.update { it.copy(loginState = null) }
    }
}