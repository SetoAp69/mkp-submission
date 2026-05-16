package com.mkp.submission.nav

import com.mkp.component.menu.Menu

sealed class NavigationRoute(
    val route: String,
    val menu: Menu?,
) {
    object LoginScreen : NavigationRoute("login", null)
    object HomeScreen : NavigationRoute("home/{user}", Menu.HOME) {
        fun navigate(user: String): String {
            return route.replace("{user}", user)
        }
    }
    object TransactionScreen : NavigationRoute("transaction", Menu.TRANSACTION)
    object MenuScreen : NavigationRoute("menu", Menu.MENU)
    object TransferScreen : NavigationRoute("transfer", null)

    companion object {
        val allRoute = listOf(
            LoginScreen, HomeScreen,
            TransactionScreen,
            MenuScreen,
            TransferScreen
        )

        fun getCurrentMenu(route: String): Menu? {
            return allRoute.find { it.route == route }?.menu
        }

        fun getMenuRoute() = listOf(HomeScreen, TransactionScreen, MenuScreen)
    }
}