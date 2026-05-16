package com.mkp.submission.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mkp.component.snackbar.OnShowSnackbar
import com.mkp.submission.ui.screen.home.view.HomeScreen
import com.mkp.submission.ui.screen.login.view.LoginScreen
import com.mkp.submission.ui.screen.transaction.view.TransactionScreen
import com.mkp.submission.ui.screen.transfer.view.TransferScreen

fun NavGraphBuilder.appGraph(
    onShowSnackBar: OnShowSnackbar,
    navHostController: NavHostController,
) {

    fun navigateTo(route: String) {
        navHostController.navigate(route)
    }

    composable(NavigationRoute.LoginScreen.route) {
        LoginScreen(
            onShowSnackbar = onShowSnackBar,
            onNavigateTo = ::navigateTo
        )
    }

    composable(NavigationRoute.MenuScreen.route) {

    }

    composable(NavigationRoute.TransferScreen.route) {

    }

    composable(NavigationRoute.TransactionScreen.route) {
        TransactionScreen()
    }

    composable(
        route = NavigationRoute.HomeScreen.route,
        arguments = listOf(
            navArgument(
                name = "user",
                builder = {
                    NavType.StringType
                }
            )
        )
    ) {
        HomeScreen(::navigateTo)
    }

    composable(NavigationRoute.TransferScreen.route) {
        TransferScreen(
            onNavigateUp = { navHostController.navigateUp() }
        )
    }
}
