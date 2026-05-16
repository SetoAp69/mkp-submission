package com.mkp.component.topbar

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.mkp.component.R
import com.mkp.component.menu.Menu
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap8
import com.mkp.component.textfield.TextField
import com.mkp.component.theme.style
import com.mkp.component.theme.theme

@Composable
fun TopBar(
    onSearch: (String) -> Unit = {},
    title: String,
    showSearchButton: Boolean = false,
    onClickMenu: (Menu) -> Unit = {},
    onBack: (() -> Unit)? = null,
) {
    var showSearchBar by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    if (showSearchBar) {
        BackHandler {
            showSearchBar = false
        }
    }

    TopAppBar(
        title = {
            if (showSearchBar) {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = itemGap8),
                    placeholder = "Search...",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardAction = KeyboardActions(
                        onSearch = {
                            onSearch(searchQuery)
                        }
                    )
                )
            } else {
                Text(
                    text = title,
                    style = style.heading2,
                    color = theme.textButtonPrimary
                )
            }
        },
        modifier = Modifier
            .clip(
                androidx.compose.foundation.shape.RoundedCornerShape(
                    bottomStart = 16.dp,
                    bottomEnd = 16.dp
                )
            )
            .background(theme.container.copy(alpha = 0.15f)),
        navigationIcon = {
            if (showSearchBar) {
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_left_line_24),
                    contentDescription = "Close Search",
                    tint = theme.textButtonPrimary,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(iconSize * 2)
                        .clickable {
                            showSearchBar = false
                        }
                )
            } else if (onBack != null) {
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_left_line_24),
                    contentDescription = "Back",
                    tint = theme.textButtonPrimary,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(iconSize * 2)
                        .clickable {
                            onBack()
                        }
                )
            } else {
                Icon(
                    painter = painterResource(R.drawable.ic_profile_line_24),
                    contentDescription = null,
                    tint = theme.textButtonPrimary,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(iconSize * 2)
                        .clickable {
                            onClickMenu(Menu.PROFILE)
                        }
                )
            }
        },
        actions = {
            if (!showSearchBar) {
                Row(
                    horizontalArrangement = Arrangement.End
                ) {
                    if (showSearchButton) {
                        Icon(
                            painter = painterResource(Menu.SEARCH.icon),
                            contentDescription = "Search",
                            tint = theme.textButtonPrimary,
                            modifier = Modifier
                                .clip(CircleShape)
                                .size(iconSize * 2)
                                .clickable {
                                    showSearchBar = true
                                }
                        )
                    }
                    Spacer(itemGap8)
                    Icon(
                        painter = painterResource(Menu.NOTIFICATION.icon),
                        contentDescription = null,
                        tint = theme.textButtonPrimary,
                        modifier = Modifier
                            .clip(CircleShape)
                            .size(iconSize * 2)
                            .clickable {
                                onClickMenu(Menu.NOTIFICATION)
                            }
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors().copy(
            containerColor = Color.Transparent
        ),
    )
}