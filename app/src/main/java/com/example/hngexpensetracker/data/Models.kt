package com.example.hngexpensetracker.data

import java.util.Date

data class Allocation(
    val id: String,
    val amount: Double,
    val description: String,
    val date: Date,
    val category: String,
    val isCredit: Boolean
)