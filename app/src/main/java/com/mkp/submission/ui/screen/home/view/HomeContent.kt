package com.mkp.submission.ui.screen.home.view

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mkp.component.card.Card
import com.mkp.component.loading.ShimmerEffect
import com.mkp.component.pullrefresh.PullRefresh
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.containerPadding
import com.mkp.component.responsive.iconSize
import com.mkp.component.responsive.itemGap4
import com.mkp.component.responsive.itemGap8
import com.mkp.component.rippple.CustomRipple
import com.mkp.component.scafold.Scaffold
import com.mkp.component.text.CurrencyText
import com.mkp.component.theme.isCompact
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.component.topbar.TopBar
import com.mkp.data.model.Card
import com.mkp.data.model.Summary
import com.mkp.submission.R
import com.mkp.submission.nav.NavigationRoute
import com.mkp.submission.ui.screen.home.model.HomeCallback
import com.mkp.submission.ui.screen.home.model.QuickAccess
import com.mkp.submission.ui.screen.home.uistate.HomeUiState
import com.mkp.submission.ui.screen.home.view.listsection.TransactionListSection

@Composable
fun HomeContent(
    uiState: HomeUiState,
    cb: HomeCallback,
    onNavigateTo: (String) -> Unit,
) {
    Scaffold(
        topBar = {
            TopBar(
                onSearch = {},
                title = uiState.user,
                showSearchButton = false,
                onClickMenu = {},
            )
        }
    ) {
        PullRefresh(
            isRefreshing = uiState.isLoading,
            onRefresh = cb.onRefresh
        ) {
            val selectedCard = uiState.cardList.firstOrNull() ?: Card("", 0L, "")
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(containerPadding),
                verticalArrangement = Arrangement.spacedBy(containerPadding)
            ) {
                BalanceSection(isLoading = uiState.isLoading, data = uiState.summary)
                QuickAccessSection(
                    onClickAction = {
                        onNavigateTo(NavigationRoute.TransferScreen.route)
                    }
                )

                if (isCompact) {
                    CardSection(selectedCard = selectedCard, isLoading = uiState.isLoading)
                    RecentActivitySection(uiState = uiState, onNavigateTo = onNavigateTo)
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(itemGap8)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            CardSection(selectedCard = selectedCard, isLoading = uiState.isLoading)
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            RecentActivitySection(uiState = uiState, onNavigateTo = onNavigateTo)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuickAccessSection(
    onClickAction: (QuickAccess) -> Unit,
) {
    val items = QuickAccess.entries.toList()

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(itemGap8)
    ) {
        items(items) { item ->
            QuickAccessItem(
                quickAccess = item,
                onClick = onClickAction
            )
        }
    }
}

@Composable
fun QuickAccessItem(
    quickAccess: QuickAccess,
    onClick: (QuickAccess) -> Unit,
) {
    Card(
        onClick = { onClick(quickAccess) }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(theme.secondary)
                    .padding(itemGap4),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(quickAccess.icon),
                    contentDescription = stringResource(quickAccess.label),
                    tint = theme.textButtonPrimary
                )
            }
            Spacer(itemGap4)
            Text(
                style = style.label,
                color = theme.textButtonPrimary,
                text = stringResource(quickAccess.label)
            )
        }
    }
}

@Composable
fun BalanceSection(
    isLoading: Boolean,
    data: Summary,
) {
    Card() {
        if (isLoading) {
            BalanceSectionLoading()
        } else {
            BalanceSectionContent(data)
        }
    }
}

@Composable
fun BalanceSectionLoading() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(itemGap4)
    ) {
        ShimmerEffect(120.dp, if (isCompact) 18.dp else 22.dp)
        ShimmerEffect(150.dp, if (isCompact) 36.dp else 42.dp)
        ShimmerEffect(150.dp)
    }
}

@Composable
fun BalanceSectionContent(
    data: Summary,
) {
    var showBalance by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(itemGap4)) {
        Text(
            text = stringResource(R.string.label_current_balance),
            style = style.label,
            color = theme.textBody
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showBalance) {
                CurrencyText(
                    amount = data.totalBalance,
                    showLabel = false,
                    textStyle = style.heading,
                    color = theme.textBody
                )
            } else {
                Text(
                    text = "\u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022",
                    style = style.heading,
                    color = theme.textBody
                )
            }

            Spacer(Modifier.weight(1f))
            Spacer(itemGap8)

            val icon = if (showBalance) {
                com.mkp.component.R.drawable.ic_visibility_line_24
            } else {
                com.mkp.component.R.drawable.ic_visibility_off_line_24
            }

            CustomRipple {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(if (isCompact) 24.dp else 26.dp)
                        .clip(CircleShape)
                        .background(theme.secondary)
                        .padding(2.dp)
                        .clickable {
                            showBalance = !showBalance
                        }
                )
            }
        }
        Row {
            @DrawableRes val icon: Int
            val label: String
            val color: Color
            if (data.growth > 0) {
                icon = com.mkp.component.R.drawable.ic_ternding_up_line_24
                label = "+"
                color = theme.success
            } else {
                icon = com.mkp.component.R.drawable.ic_trending_down_line_24
                label = "-"
                color = theme.danger
            }
            val growth = "%.1f".format(data.growth) + "%"

            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier.size(containerPadding),
                tint = color
            )
            Spacer(itemGap4)
            Text(
                text = "$label$growth",
                color = color,
                style = style.body
            )
        }
    }
}

@Composable
fun RecentActivitySection(
    uiState: HomeUiState,
    onNavigateTo: (String) -> Unit,
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.label_recent_activity),
                color = theme.textBody,
                style = style.title
            )
            Text(
                text = stringResource(R.string.label_more),
                color = theme.textBody,
                style = style.label,
                modifier = Modifier.clickable() {
                    onNavigateTo(NavigationRoute.TransactionScreen.route)
                }
            )
        }
        Spacer(containerPadding)
        TransactionListSection(
            isLoading = uiState.isLoading,
            data = uiState.recentTransaction
        )
    }
}

@Composable
fun CardSection(
    selectedCard: Card,
    isLoading: Boolean,
) {
    Card {
        if (isLoading) {
            CardSectionLoading()
        } else {
            CardSectionContent(selectedCard)
        }
    }
}

@Composable
fun CardSectionContent(
    selectedCard: Card,
) {
    var showSelector by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(itemGap4)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Icon(
                painter = painterResource(com.mkp.component.R.drawable.ic_card_fill_24),
                tint = theme.textBody,
                contentDescription = null,
                modifier = Modifier.size(iconSize)
            )
            Spacer(Modifier.weight(1f))
            Row(
                modifier = Modifier.clickable {
                    showSelector = true
                }
            ) {
                val rotationState by animateFloatAsState(if (showSelector) 270F else 0F)
                Text(
                    text = selectedCard.id.takeLast(4),
                    style = style.bodyTitle,
                    color = theme.textBody
                )
                Icon(
                    painterResource(com.mkp.component.R.drawable.ic_chevron_left_line_24),
                    tint = theme.textBody,
                    modifier = Modifier
                        .size(if (isCompact) 16.dp else 18.dp)
                        .rotate(rotationState),
                    contentDescription = null
                )
            }
        }
        Text(
            text = selectedCard.name,
            color = theme.textBody,
            style = style.body
        )
        CurrencyText(
            amount = selectedCard.balance,
            showLabel = false,
            color = theme.textBody,
            textStyle = style.heading2
        )

    }
}

@Composable
fun CardSectionLoading() {
    Column(
        verticalArrangement = Arrangement.spacedBy(itemGap4)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Icon(
                painter = painterResource(com.mkp.component.R.drawable.ic_card_fill_24),
                tint = theme.textBody,
                contentDescription = null,
                modifier = Modifier.size(iconSize)
            )
            Spacer(Modifier.weight(1f))
            ShimmerEffect(80.dp)
        }
        ShimmerEffect(80.dp)
        ShimmerEffect(120.dp)
    }
}
