package com.example.hngexpensetracker.data

import java.util.Calendar

object MockData {
    fun getTransactions(): List<Allocation> {
        val calendar = Calendar.getInstance()
        return listOf(
            Allocation(
                id = "1",
                amount = 45.0,
                description = "Transport",
                date = calendar.apply { add(Calendar.HOUR, -2) }.time,
                category = "Transport",
                isCredit = false
            ),
            Allocation(
                id = "2",
                amount = 120.50,
                description = "Dining Out",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -1) }.time,
                category = "Dining Out",
                isCredit = false
            ),
            Allocation(
                id = "3",
                amount = 2500.00,
                description = "Groceries",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -2) }.time,
                category = "Groceries",
                isCredit = true
            ),
            Allocation(
                id = "4",
                amount = 15.99,
                description = "Utilities",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -3) }.time,
                category = "Utilities",
                isCredit = false
            ),
            Allocation(
                id = "5",
                amount = 85.00,
                description = "Entertainment",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -4) }.time,
                category = "Entertainment",
                isCredit = false
            ),
            Allocation(
                id = "6",
                amount = 120.00,
                description = "Technology",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -3) }.time,
                category = "Technology",
                isCredit = false
            ),
            Allocation(
                id = "7",
                amount = 45.50,
                description = "Payment",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -2) }.time,
                category = "Payment",
                isCredit = false
            ),
            Allocation(
                id = "8",
                amount = 15.99,
                description = "Subscription",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -6) }.time,
                category = "Subscription",
                isCredit = false
            ),
            Allocation(
                id = "9",
                amount = 30.00,
                description = "Communication",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -1) }.time,
                category = "Communication",
                isCredit = false
            ),
            Allocation(
                id = "10",
                amount = 200.00,
                description = "Technology",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -7) }.time,
                category = "Technology",
                isCredit = false
            ),
            Allocation(
                id = "11",
                amount = 75.00,
                description = "Payment",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -5) }.time,
                category = "Payment",
                isCredit = true
            ),
            Allocation(
                id = "12",
                amount = 9.99,
                description = "Subscription",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -8) }.time,
                category = "Subscription",
                isCredit = false
            ),
            Allocation(
                id = "13",
                amount = 60.00,
                description = "Communication",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -9) }.time,
                category = "Communication",
                isCredit = false
            ),
            Allocation(
                id = "14",
                amount = 150.00,
                description = "Technology",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -10) }.time,
                category = "Technology",
                isCredit = false
            ),
            Allocation(
                id = "15",
                amount = 500.00,
                description = "Payment",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -11) }.time,
                category = "Payment",
                isCredit = true
            ),
            Allocation(
                id = "16",
                amount = 12.49,
                description = "Subscription",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -12) }.time,
                category = "Subscription",
                isCredit = false
            ),
            Allocation(
                id = "17",
                amount = 25.00,
                description = "Communication",
                date = calendar.apply { add(Calendar.DAY_OF_YEAR, -13) }.time,
                category = "Communication",
                isCredit = false
            )
        )
    }
}