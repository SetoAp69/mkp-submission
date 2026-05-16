package com.mkp.component.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.mkp.component.theme.style
import com.mkp.component.theme.theme
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.temporal.ChronoUnit


@Composable
fun DateText(
    string: String,
) {
    val ldt = string.toLocalDateTime()
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")

    Text(
        text = ldt.format(formatter),
        color = theme.textBody,
        style = style.body
    )
}

@Composable
fun HistoryDateText(
    dateString: String,
) {
    val ldt = dateString.toLocalDateTime()
    val now = LocalDateTime.now()

    val minutesAgo = ChronoUnit.MINUTES.between(ldt, now)
    val hoursAgo = ChronoUnit.HOURS.between(ldt, now)
    val daysAgo = ChronoUnit.DAYS.between(ldt.toLocalDate(), now.toLocalDate())

    val text = when {
        minutesAgo < 1 -> "just now"
        minutesAgo < 60 -> "$minutesAgo min ago"
        hoursAgo < 24 && ldt.toLocalDate() == now.toLocalDate() -> "$hoursAgo hour ago"
        daysAgo == 1L -> "Yesterday"
        else -> "${ldt.month.name.formatMonth()} ${ldt.dayOfMonth}"
    }

    Text(
        text = text,
        color = theme.textBody,
        style = style.body
    )
}

private fun String.formatMonth(): String {
    return this.lowercase().replaceFirstChar {
        it.uppercase()
    }
}

private fun String.toLocalDateTime(): LocalDateTime {
    return try {
        LocalDateTime.parse(this)
    } catch (e: DateTimeParseException) {
        LocalDateTime.now()
    }

}
