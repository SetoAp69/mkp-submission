package com.mkp.submission.nav

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEach
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mkp.component.menu.Menu
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap4
import com.mkp.component.rippple.CustomRipple
import com.mkp.component.snackbar.SnackbarHost
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.submission.R
import kotlinx.coroutines.launch

@Composable
fun NavHost() {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var successState: Boolean? by remember { mutableStateOf(null) }

    fun showSnackBar(msg: String, isSuccess: Boolean) {
        scope.launch {
            successState = isSuccess
            snackbarHostState.showSnackbar(msg)
        }
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentMenu = navBackStackEntry?.destination?.route?.let {
        NavigationRoute.getCurrentMenu(it)
    }
    val listRoute = NavigationRoute.getMenuRoute()

    NavHost(
        snackbarHostState = snackbarHostState,
        isSuccess = successState,
        listRoute = listRoute,
        currentMenu = currentMenu,
        onMenuChange = {
            navController.navigate(it)
        },
    ) {
        NavHost(
            navController = navController,
            startDestination = NavigationRoute.LoginScreen.route
        ) {
            appGraph(
                onShowSnackBar = { msg, success -> showSnackBar(msg, success) },
                navHostController = navController
            )
        }
    }

}


@Composable
fun NavHost(
    listRoute: List<NavigationRoute>,
    currentMenu: Menu?,
    onMenuChange: (String) -> Unit,
    isSuccess: Boolean?,
    snackbarHostState: SnackbarHostState,
    content: @Composable () -> Unit,
) {
    val listMenu = listRoute.mapNotNull { it.menu }
    val menuInListMenu = currentMenu in listMenu

    Log.d("MENU", "$currentMenu")

    val showBottomBar = isCompact && menuInListMenu
    val showNavRail = !isCompact && menuInListMenu

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                state = isSuccess ?: false
            )
        },
        bottomBar = {
            if (showBottomBar) {
                BottomBar(
                    listRoute = listRoute,
                    currentMenu = currentMenu,
                    onMenuChange = { onMenuChange(it) },
                )
            }
        }

    ) { paddingValues ->
        if (showNavRail) {
            NavigationRail(
                listMenuRoute = listRoute,
                currentMenu = currentMenu,
                onMenuChange = { onMenuChange(it) },
                contentPadding = paddingValues
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = if (showBottomBar) paddingValues.calculateBottomPadding() else 0.dp
                )
        ) {
            content()
        }
    }
}

@Composable
fun BottomBar(
    listRoute: List<NavigationRoute>,
    currentMenu: Menu?,
    onMenuChange: (String) -> Unit,
) {
    BottomAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .clip(androidx.compose.foundation.shape.RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(theme.container.copy(0.7f))
        ,
        contentPadding = PaddingValues(0.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listRoute.fastForEach { route ->
                route.menu?.let { menu ->
                    BottomBarMenu(
                        menu = menu,
                        isSelected = currentMenu == menu,
                        onClick = {
                            onMenuChange(route.route)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun BottomBarMenu(
    menu: Menu,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val icon = if (isSelected) menu.selectedIcon else menu.icon
    val backgroundColor = if (isSelected) theme.primary else Color.Transparent
    val contentColor = if(isSelected) theme.white else theme.textButtonPrimary

    CustomRipple {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(color = backgroundColor, shape = RoundedCornerShape(8.dp))
                .padding(itemGap4)
                .clickable(!isSelected) {
                    onClick()
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = stringResource(menu.title),
                tint = contentColor,
                modifier = Modifier.size(iconSize)
            )
            itemGap4
            Text(
                text = stringResource(menu.title),
                color = contentColor,
                style = style.bodyTitle
            )
        }
    }
}

@Composable
fun NavigationRail(
    listMenuRoute: List<NavigationRoute>,
    onMenuChange: (String) -> Unit,
    currentMenu: Menu?,
    contentPadding: PaddingValues,
) {
    NavigationRail(
        modifier = Modifier
            .shadow(1.dp)
            .padding(contentPadding),
//        containerColor = ,
//        contentColor = ,
        header = {
            Text(
                text = stringResource(R.string.app_name),
                style = style.heading,
                color = theme.textButtonPrimary
            )
        },
//        windowInsets =
    ) {
        listMenuRoute.fastForEach { route ->
            route.menu?.let { menu ->
                NavigationRailItem(
                    isSelected = menu == currentMenu,
                    menu = menu,
                    onClick = {
                        onMenuChange(route.route)
                    }
                )

            }
        }
    }
}

@Composable
fun NavigationRailItem(
    isSelected: Boolean,
    menu: Menu,
    onClick: () -> Unit,
) {
    val icon = if (isSelected) menu.selectedIcon else menu.icon
    NavigationRailItem(
        selected = isSelected,
        onClick = onClick,
        icon = {
            Icon(
                painter = painterResource(icon),
                contentDescription = stringResource(menu.title),
                modifier = Modifier.size(iconSize),
                tint = theme.textButtonPrimary
            )
        },
        enabled = true,
        label = {
            Text(
                text = stringResource(menu.title),
                color = theme.textButtonPrimary,
                style = style.label
            )
        },
        alwaysShowLabel = false,
        colors = NavigationRailItemColors(
            selectedIconColor = theme.textButtonPrimary,
            selectedTextColor = theme.textButtonPrimary,
            selectedIndicatorColor = theme.primary,
            unselectedIconColor = Color.Transparent,
            unselectedTextColor = theme.textButtonPrimary,
            disabledIconColor = theme.disabled,
            disabledTextColor = theme.disabled
        ),
    )
}