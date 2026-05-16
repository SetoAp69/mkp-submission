package com.mkp.component.pullrefresh

import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.mkp.component.theme.theme

@Composable
fun PullRefresh(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    content: @Composable () -> Unit,
) {
    val state = rememberPullToRefreshState()
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        state = state,
        contentAlignment = Alignment.TopCenter,
        indicator = {
            Indicator(
                state = state,
                isRefreshing = isRefreshing,
                containerColor = theme.container,
                color = theme.primary,
//                threshold = 50.dp,
//                maxDistance = 50.dp
            )
        },
    ) {
        content()
    }

}