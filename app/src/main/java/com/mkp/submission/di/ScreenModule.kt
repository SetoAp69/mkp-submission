package com.mkp.submission.di

import com.mkp.submission.ui.screen.home.viewmodel.HomeViewModel
import com.mkp.submission.ui.screen.login.viewmodel.LoginViewModel
import com.mkp.submission.ui.screen.transaction.viewmodel.TransactionViewModel
import com.mkp.submission.ui.screen.transfer.viewmodel.TransferViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object ScreenModule {
    operator fun invoke() = module {
        viewModelOf(::LoginViewModel)
        viewModelOf(::TransferViewModel)
        viewModelOf(::HomeViewModel)
        viewModelOf(::TransactionViewModel)
    }
}