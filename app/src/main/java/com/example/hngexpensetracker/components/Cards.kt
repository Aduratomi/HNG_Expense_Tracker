package com.example.hngexpensetracker.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Subscriptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.data.Allocation
import com.example.hngexpensetracker.data.MockData
import java.util.Calendar

@Composable
fun DashboardCard(
    currencySymbol: String = "$",
    modifier: Modifier = Modifier
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(212.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF00327D),
                            Color(0xFF0047AB),
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .align(Alignment.TopStart),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "LIQUID WEALTH PORTFOLIO",
                        fontFamily = fontFamily2,
                        fontSize = 10.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Surface(
                        color = Color(0xFF4EDEA3).copy(alpha = 0.2f),
                        shape = RoundedCornerShape(50.dp),
                        modifier = modifier
                            .offset(0.dp, 0.dp)
                            .height(24.dp)
                            .width(69.dp)
                    ) {
                        Text(
                            text = "+12.5%",
                            fontFamily = fontFamily2,
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            color = Color(0xFF4EDEA3),
                            modifier = Modifier.offset(12.dp,4.dp),
                           // style = MaterialTheme.typography.labelSmall
                        )
                    }
                }

                //Spacer(Modifier.height(12.dp))
                Column(
                    Modifier
                        .height(60.dp)
                        .width(294.dp)
                ) {
                    Text(
                        text = "${currencySymbol}42,950.40",
                        fontFamily = fontFamily1,
                        fontSize = 30.sp,
                        lineHeight = 36.sp,
                        color = Color.White,
                    )
                    Text(
                        text = "Market valuation as of today",
                        lineHeight = 20.sp,
                        fontSize = 14.sp,
                        fontFamily = italicfontFamily2,
                        color = Color.White.copy(alpha = 0.4f)
                    )
                }

                Row(
                    Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = { /* Deposit */ },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "DEPOSIT",
                            fontFamily = boldfontFamily1,
                            fontSize = 18.sp,
                            lineHeight = 12.sp,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(
                        onClick = { /* Withdraw */ },
                        modifier = Modifier
                            .height(46.dp)
                            .weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "WITHDRAW",
                            fontFamily = boldfontFamily1,
                            fontSize = 17.sp,
                            lineHeight = 12.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AllocationsItem(
    allocation: Allocation
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        item { Surface(
            modifier = Modifier.size(48.dp),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = getIconForCategory(allocation.category),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        } }
        item {
            Spacer(modifier = Modifier.width(16.dp))
        }
        item {
            Row(
                modifier = Modifier.width(200.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "40",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "30",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }
        }
        item {
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "20",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    // color = if (transaction.isCredit) Color(0xFF4CAF50) else MaterialTheme.colorScheme.error
                )

            }
        }
    }
}

fun getIconForCategory(category: String): ImageVector {
    return when (category) {
        "Transport" -> Icons.Default.DirectionsCar
        "Dining Out" -> Icons.Default.Restaurant
        "Groceries" -> Icons.Default.LocalGroceryStore
        "Utilities" -> Icons.Default.Restaurant
        "Entertainment" -> Icons.Default.DirectionsCar
        "Technology" -> Icons.Default.Devices
        "Payment" -> Icons.Default.Payments
        "Subscription" -> Icons.Default.Subscriptions
        "Communication" -> Icons.Default.Chat
        else -> Icons.Default.Category
    }
}

@Composable
fun AllocationsCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
){
    Card(
        modifier = Modifier
            .width(165.dp)
            .height(170.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF2F4F6)
        )
    ) {
        content()
    }
}

@Composable
fun  AllocationItem(
    transaction: Allocation,
    color: Color,
    currencySymbol: String = "$"
){
    val progress = (transaction.amount / 500).coerceIn(0.0, 1.0).toFloat()


    AllocationsCard(
        Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getIconForCategory(transaction.category),
                    tint = Color.Blue,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                //Icon(Icons.Rounded.ArrowUpward, null, tint = color, modifier = Modifier.size(16.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = transaction.description, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Text(
                text = "${if (transaction.isCredit) "+" else "-"} ${currencySymbol}${
                    String.format(
                        "%.2f",
                        transaction.amount
                    )
                }",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1f))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                color = color,
                trackColor = Color.LightGray.copy(alpha = 0.3f)
            )
        }
    }
}


@Composable
fun AllocationsRow(
    currencySymbol: String = "$"
) {
    val allocations = MockData.getTransactions().take(5)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        itemsIndexed(allocations) { index, allocation ->

            val color = if (index % 2 == 0) {
                Color.Blue   // even index → blue
            } else {
                Color.Red    // odd index → red
            }

            AllocationItem(
                transaction = allocation,
                color = color,
                currencySymbol = currencySymbol
            )
        }
    }
}

@Composable
fun SpendingVelocityCard(
    currencySymbol: String = "$"
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Spending Velocity",
                        fontFamily = boldfontFamily1,
                        fontSize = 18.sp,
                        color = Color.Black
                    )
                    Text(
                        "Trend relative to baseline",
                        fontFamily = regularfontFamily2,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
                Box(
                    modifier = Modifier
                        .background(Color(0xFFF2F4F6), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        "↘ 12.4%",
                        fontFamily = boldfontFamily1,
                        fontSize = 12.sp,
                        color = Color(0xFF00327D)
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            // Simple Bar Chart Placeholder
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                val data = listOf(0.4f, 0.6f, 0.8f, 0.5f, 0.7f, 0.9f, 0.6f)
                val days = listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")
                data.forEachIndexed { index, value ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .width(24.dp)
                                .height(100.dp * value)
                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                .background(if (index == 5) Color(0xFF00327D) else Color(0xFF00327D).copy(alpha = 0.3f))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(days[index], fontSize = 10.sp, fontFamily = regularfontFamily2, color = Color.Gray)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF2F4F6), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.DirectionsCar,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Color.Black
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Budget Remaining", fontFamily = regularfontFamily2, fontSize = 14.sp)
                    }
                    Text("${currencySymbol}1,240.00", fontFamily = boldfontFamily1, fontSize = 14.sp)
                }
            }
        }
    }
}
