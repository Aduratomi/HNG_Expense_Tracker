package com.example.hngexpensetracker.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily2
import com.example.hngexpensetracker.components.regularfontFamily2
import com.example.hngexpensetracker.components.SpendingVelocityCard

@Composable
fun InsightsScreen(
    currencySymbol: String = "$"
) {
    var selectedTab by remember { mutableIntStateOf(2) } // Monthly selected

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FB)),
        contentPadding = PaddingValues(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                Text(
                    "PERFORMANCE ANALYTICS",
                    fontFamily = fontFamily2,
                    fontSize = 10.sp,
                    color = Color.Gray
                )
                Text(
                    "Financial Insights",
                    fontFamily = boldfontFamily1,
                    fontSize = 24.sp,
                    color = Color(0xFF00327D)
                )
            }
        }

        item {
            TabSelector(selectedTab) { selectedTab = it }
        }

        item {
            SpendingVelocityCard(currencySymbol)
        }

        item {
            SeptemberBudgetsSection(currencySymbol)
        }

        item {
            AllocationDonutSection(currencySymbol)
        }

        item {
            SmartSuggestionsSection()
        }

        item {
            SmartAllocationDetectedCard(currencySymbol)
        }
    }
}

@Composable
fun TabSelector(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val tabs = listOf("Daily", "Weekly", "Monthly")
        tabs.forEachIndexed { index, title ->
            val isSelected = selectedTab == index
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) Color(0xFFF2F4F6) else Color.Transparent)
                    .clickable { onTabSelected(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    title,
                    fontFamily = if (isSelected) boldfontFamily1 else regularfontFamily2,
                    fontSize = 14.sp,
                    color = if (isSelected) Color(0xFF00327D) else Color.Gray
                )
            }
        }
    }
}

@Composable
fun SeptemberBudgetsSection(currencySymbol: String = "$") {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text("MONTHLY OVERVIEW", fontFamily = fontFamily2, fontSize = 10.sp, color = Color.Gray)
        Text("September Budgets", fontFamily = boldfontFamily1, fontSize = 20.sp, color = Color.Black)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "You've utilized 64% of your total monthly allowance. Your trajectory suggests you'll remain within limits by month-end.",
            fontFamily = regularfontFamily2,
            fontSize = 14.sp,
            color = Color.Gray,
            lineHeight = 20.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Total spent", fontFamily = regularfontFamily2, fontSize = 12.sp, color = Color.Gray)
                Text("${currencySymbol}4,280.00", fontFamily = boldfontFamily1, fontSize = 24.sp, color = Color(0xFF00327D))
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.64f },
                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                    color = Color(0xFF00327D),
                    trackColor = Color(0xFFF2F4F6)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("of ${currencySymbol}6,700.00 total budget", fontFamily = regularfontFamily2, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun AllocationDonutSection(currencySymbol: String = "$") {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Allocation", fontFamily = boldfontFamily1, fontSize = 18.sp)
                TextButton(onClick = {}) {
                    Text("View All", fontFamily = boldfontFamily1, fontSize = 14.sp, color = Color(0xFF00327D))
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(100.dp)) {
                    Canvas(modifier = Modifier.size(100.dp)) {
                        drawArc(Color(0xFF00327D), -90f, 180f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
                        drawArc(Color(0xFF4EDEA3), 90f, 90f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
                        drawArc(Color(0xFFD6E3FF), 180f, 90f, false, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Total", fontSize = 10.sp, fontFamily = regularfontFamily2, color = Color.Gray)
                        Text("${currencySymbol}14.2k", fontSize = 16.sp, fontFamily = boldfontFamily1)
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LegendItem(Color(0xFF00327D), "Housing & Utilities", "45%")
                    LegendItem(Color(0xFF4EDEA3), "Investments", "25%")
                    LegendItem(Color(0xFFD6E3FF), "Lifestyle", "15%")
                    LegendItem(Color(0xFFF2F4F6), "Others", "15%")
                }
            }
        }
    }
}

@Composable
fun LegendItem(color: Color, label: String, percent: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, modifier = Modifier.weight(1f), fontSize = 12.sp, fontFamily = regularfontFamily2)
        Text(percent, fontSize = 12.sp, fontFamily = boldfontFamily1)
    }
}

@Composable
fun SmartSuggestionsSection() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Smart Suggestions", fontFamily = boldfontFamily1, fontSize = 18.sp)
            TextButton(onClick = {}) {
                Text("View All", fontFamily = boldfontFamily1, fontSize = 14.sp, color = Color(0xFF00327D))
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        SuggestionCard(
            title = "Optimize Subscriptions",
            desc = "You have 2 overlapping streaming services. Consolidating could save you $24.50/mo.",
            badgeText = "HIGH IMPACT",
            badgeColor = Color(0xFF4EDEA3),
            actionText = "Take Action"
        )
        Spacer(modifier = Modifier.height(12.dp))
        SuggestionCard(
            title = "Investment Rebalance",
            desc = "Your Lifestyle allocation is exceeding targets. Shift $200 to your index fund.",
            badgeText = "STRATEGY",
            badgeColor = Color(0xFF00327D).copy(alpha = 0.1f),
            badgeTextColor = Color(0xFF00327D),
            actionText = "Review Portfolio"
        )
    }
}

@Composable
fun SuggestionCard(title: String, desc: String, badgeText: String, badgeColor: Color, badgeTextColor: Color = Color.White, actionText: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF2F4F6)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color(0xFF00327D))
                }
                Box(modifier = Modifier.background(badgeColor, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)) {
                    Text(badgeText, fontSize = 10.sp, color = badgeTextColor, fontFamily = boldfontFamily1)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(title, fontFamily = boldfontFamily1, fontSize = 16.sp)
            Text(desc, fontFamily = regularfontFamily2, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(actionText, color = Color(0xFF00327D), fontFamily = boldfontFamily1, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color(0xFF00327D))
            }
        }
    }
}

@Composable
fun SmartAllocationDetectedCard(currencySymbol: String = "$") {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF00327D))
    ) {
        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
             Box(contentAlignment = Alignment.Center, modifier = Modifier.size(100.dp)) {
                Canvas(modifier = Modifier.size(100.dp)) {
                    drawArc(Color.White.copy(alpha = 0.2f), 0f, 360f, false, style = Stroke(8.dp.toPx()))
                    drawArc(Color(0xFF4EDEA3), -90f, 270f, false, style = Stroke(8.dp.toPx(), cap = StrokeCap.Round))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("75%", fontSize = 20.sp, fontFamily = boldfontFamily1, color = Color.White)
                    Text("GOAL", fontSize = 10.sp, fontFamily = regularfontFamily2, color = Color.White.copy(alpha = 0.7f))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Smart Allocation Detected", fontFamily = boldfontFamily1, fontSize = 20.sp, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "We noticed you've spent 40% less on Transport this month. Would you like to re-allocate ${currencySymbol}150 towards your \"Vacation Fund\"?",
                fontFamily = regularfontFamily2,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.7f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Allocate Now", color = Color(0xFF00327D), fontFamily = boldfontFamily1, fontSize = 16.sp)
            }
        }
    }
}
