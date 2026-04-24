package com.example.hngexpensetracker.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily2
import com.example.hngexpensetracker.components.getIconForCategory
import com.example.hngexpensetracker.components.regularfontFamily2
import com.example.hngexpensetracker.data.Allocation
import com.example.hngexpensetracker.data.MockData
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun LedgerScreen(
    onBackClick: () -> Unit = {},
    currencySymbol: String = "$"
) {
    val transactions = MockData.getTransactions()

    Scaffold(
        containerColor = Color(0xFFF8F9FB),
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 48.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color(0xFF00327D)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Recent Ledgers",
                    fontFamily = boldfontFamily1,
                    fontSize = 20.sp,
                    color = Color(0xFF00327D)
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(transactions) { transaction ->
                LedgerItem(transaction, currencySymbol)
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                NewEntryCard()
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
fun LedgerItem(transaction: Allocation, currencySymbol: String = "$") {
    val timeFormatter = SimpleDateFormat("h:mm a", Locale.getDefault())
    val dateFormatter = SimpleDateFormat("MMM dd", Locale.getDefault())

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF2F4F6)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getIconForCategory(transaction.category),
                    contentDescription = null,
                    tint = Color(0xFF00327D),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = transaction.description,
                        fontFamily = boldfontFamily1,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Text(
                        text = "${if (transaction.isCredit) "" else "-"}${currencySymbol}${String.format(Locale.US, "%.2f", transaction.amount)}",
                        fontFamily = boldfontFamily1,
                        fontSize = 16.sp,
                        color = if (transaction.isCredit) Color(0xFF4EDEA3) else Color(0xFFD32F2F)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${transaction.category.uppercase()} • ${timeFormatter.format(transaction.date)}",
                        fontFamily = regularfontFamily2,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = dateFormatter.format(transaction.date).uppercase(),
                        fontFamily = regularfontFamily2,
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

@Composable
fun NewEntryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFD6E3FF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CreditCard,
                    contentDescription = null,
                    tint = Color(0xFF00327D),
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "New Entry",
                fontFamily = boldfontFamily1,
                fontSize = 18.sp,
                color = Color.Black
            )

            Text(
                text = "Record a new Allocation",
                fontFamily = regularfontFamily2,
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00327D))
            ) {
                Text(
                    text = "Quick Add",
                    fontFamily = boldfontFamily1,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}
