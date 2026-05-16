package com.mkp.data.source

import com.mkp.data.model.Card
import com.mkp.data.model.Summary
import com.mkp.data.model.Transaction
import com.mkp.data.model.TransactionType
import com.mkp.data.model.TransferRecipient

object Dummy {
    val cards = listOf(
        Card(id = "1234567812345678", balance = 25000000L, name = "Main Account"),
        Card(id = "8765432187654321", balance = 5000000L, name = "Savings"),
        Card(id = "1122334455667788", balance = 1500000L, name = "Travel Fund")
    )

    val transactions = listOf(
        Transaction(
            title = "Coffee Shop",
            type = TransactionType.FOOD,
            date = "2026-05-15",
            amount = 45000L
        ),
        Transaction(
            title = "Grocery Store",
            type = TransactionType.SHOPPING,
            date = "2026-05-14",
            amount = 350000L
        ),
        Transaction(
            title = "Internet Bill",
            type = TransactionType.BILL,
            date = "2026-05-12",
            amount = 450000L
        ),
        Transaction(
            title = "Salary",
            type = TransactionType.DEPOSIT,
            date = "2026-05-01",
            amount = 15000000L
        ),
        Transaction(
            title = "Dinner",
            type = TransactionType.FOOD,
            date = "2026-05-05",
            amount = 120000L
        )
    )

    val summary = Summary(
        totalBalance = 31500000L,
        monthSpendingList = listOf(
            Pair("Food", 165000.0),
            Pair("Shopping", 350000.0),
            Pair("Bills", 450000.0)
        ),
        monthlySpendingTotal = 965000L,
        growth = 12.5
    )

    val recipients = listOf(
        TransferRecipient(
            id = "rec_001",
            name = "Aditya Wijaya",
            bankName = "Bank Central Asia (BCA)",
            accountNumber = "8012345678",
            initials = "AW"
        ),
        TransferRecipient(
            id = "rec_002",
            name = "Siti Rahmawati",
            bankName = "Bank Rakyat Indonesia (BRI)",
            accountNumber = "002101234567503",
            initials = "SR"
        ),
        TransferRecipient(
            id = "rec_003",
            name = "Budi Santoso",
            bankName = "Bank Mandiri",
            accountNumber = "1230009876543",
            initials = "BS"
        ),
        TransferRecipient(
            id = "rec_004",
            name = "Dewi Lestari",
            bankName = "Bank Negara Indonesia (BNI)",
            accountNumber = "0123456789",
            initials = "DL"
        ),
        TransferRecipient(
            id = "rec_005",
            name = "Eko Prasetyo",
            bankName = "Bank Syariah Indonesia (BSI)",
            accountNumber = "7123456789",
            initials = "EP"
        )
    )

    fun createRecipient(
        accountNumber: String,
        bankName: String,
    ) = TransferRecipient(
        id = "123123123123",
        name = "Jane Doe",
        bankName = bankName,
        accountNumber = accountNumber,
        initials = "Jane"
    )
}