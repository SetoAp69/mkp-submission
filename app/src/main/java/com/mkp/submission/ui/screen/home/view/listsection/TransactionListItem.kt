package com.mkp.submission.ui.screen.home.view.listsection

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mkp.component.R
import com.mkp.component.card.Card
import com.mkp.component.loading.ShimmerEffect
import com.mkp.component.responsive.Spacer
import com.mkp.component.responsive.itemGap4
import com.mkp.component.responsive.itemGap8
import com.mkp.component.text.CurrencyText
import com.mkp.component.text.HistoryDateText
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import com.mkp.data.model.Transaction
import com.mkp.data.model.TransactionType

@Composable
fun TransactionListSection(
    isLoading: Boolean,
    data: List<Transaction>,
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(itemGap4),
//        contentPadding = PaddingValues(containerPadding)
    ) {
        if (isLoading) {
            items(5) {
                TransactionListItemLoading()
            }
        } else {
            items(data) { item ->
                TransactionListItem(item)
            }
        }
    }
}

@Composable
fun TransactionListItem(
    transaction: Transaction,
) {
    Card() {
        @DrawableRes val icon = transaction.type.getTransactionIcon()
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier
                    .clip(RoundedCornerShape(itemGap8))
                    .background(theme.secondary)
                    .size(40.dp)
                    .padding(4.dp),
                painter = painterResource(icon),
                contentDescription = null,
                tint = theme.textButtonPrimary
            )
            Spacer(8.dp)
            Column(horizontalAlignment = Alignment.Start) {
                Text(
                    text = transaction.title,
                    style = style.bodyTitle,
                    color = theme.textBody
                )
                Spacer(itemGap4)
                HistoryDateText(transaction.date)
            }
            Spacer(modifier = Modifier.weight(1f))
            Spacer(itemGap4)
            CurrencyText(
                amount = transaction.amount,
                textStyle = style.title,
            )
        }
    }
}

@Composable
fun TransactionListItemLoading() {
    Card() {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            ShimmerEffect(40.dp, 40.dp)
            Spacer(8.dp)
            Column(horizontalAlignment = Alignment.Start) {
                ShimmerEffect(120.dp)
                ShimmerEffect(60.dp)
            }
            Spacer(modifier = Modifier.weight(1f))
            Spacer(itemGap4)
            ShimmerEffect(60.dp)
        }
    }
}

private fun TransactionType.getTransactionIcon(): Int {
    return when (this) {
        TransactionType.SHOPPING -> R.drawable.ic_shopping_bag_line_24
        TransactionType.DEPOSIT -> R.drawable.ic_bank_line_24
        TransactionType.FOOD -> R.drawable.ic_food_line_24
        TransactionType.BILL -> R.drawable.ic_receipt_line_24
    }
}
