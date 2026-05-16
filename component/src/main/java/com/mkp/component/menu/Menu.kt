package com.mkp.component.menu

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.mkp.component.R

enum class Menu(
    @param:StringRes val title: Int,
    @param:DrawableRes val icon: Int,
    @param:DrawableRes val selectedIcon: Int = icon,
) {
    SEARCH(
        R.string.label_search,
        R.drawable.ic_search_line_24
    ),
    HOME(
        R.string.label_home,
        R.drawable.ic_grid_line_24,
        R.drawable.ic_grid_fill_24
    ),
    CARD(
        R.string.label_card,
        R.drawable.ic_card_line_24,
        R.drawable.ic_card_fill_24
    ),
    MENU(
        R.string.label_menu,
        R.drawable.ic_menu_line_24
    ),
    TRANSACTION(
        R.string.label_transaction,
        R.drawable.ic_receipt_line_24
    ),
    WALLET(
        R.string.label_wallet,
        R.drawable.ic_wallet_line_24,
        R.drawable.ic_wallet_fill_24
    ),
    NOTIFICATION(
        R.string.label_notification,
        R.drawable.ic_notification_line_24
    ),
    PROFILE(
        R.string.label_profile,
        R.drawable.ic_profile_line_24,
        R.drawable.ic_profile_fill_24
    );

//    companion object {
//        @Composable
//        fun fromTitle(label: String?): Menu? {
//            return entries.find {
//                stringResource(it.title) == label
//            }
//        }
//    }
}