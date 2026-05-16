package com.mkp.submission.ui.screen.home.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.mkp.component.R

enum class QuickAccess(
    @param:StringRes val label:Int,
    @param:DrawableRes val icon :Int,
) {
    QRIS(
        R.string.label_qris,
        R.drawable.ic_qr_scanner_line_24
    ),
    TRANSFER(
        R.string.label_transfer,
        R.drawable.ic_send_money_line_24
    )
}