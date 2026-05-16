package com.mkp.submission.ui.screen.login.model

import android.content.Context
import com.mkp.submission.R

data class LoginForm(
    val username: String = "",
    val password: String = "",

    val usernameError: String? = null,
    val passwordError: String? = null,
) {
    fun validatePassword(context: Context): String? {
        return when {
            password.isBlank() -> context.getString(R.string.msg_error_password_empty)
            password.length < 6 -> context.getString(R.string.msg_error_password_length)
            else -> null
        }
    }

    fun validateUsername(context: Context): String? {
        return when {
            username.isBlank() -> context.getString(R.string.msg_error_username_empty)
            else -> null
        }
    }

    fun isValid(): Boolean =
        listOf(usernameError, passwordError).all { it == null }

}
