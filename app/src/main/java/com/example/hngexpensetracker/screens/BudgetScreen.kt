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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily2
import com.example.hngexpensetracker.components.regularfontFamily2
import com.example.hngexpensetracker.components.SpendingVelocityCard

@Composable
fun BudgetScreen(
    currencySymbol: String = "$",
    onViewAllClick: () -> Unit = {},
    onAddCategoryClick: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FB)),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            MonthlyBurnCard(currencySymbol)
        }
        item {
            SpendingVelocityCard(currencySymbol)
        }
        item {
            CategorySection(onAddCategoryClick)
        }
        item {
            AddCategoryButton(onAddCategoryClick)
        }
        item {
            BudgetCategoriesHeader(onViewAllClick)
        }
        items(getBudgetCategories()) { category ->
            BudgetCategoryItem(category, currencySymbol)
        }
    }
}

@Composable
fun MonthlyBurnCard(currencySymbol: String = "$") {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0051D5))
    ) {
        Column(
            modifier = Modifier
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF0051D5), Color(0xFF00327D))
                    )
                )
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "MONTHLY BURN",
                    fontFamily = fontFamily2,
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
                Box(
                    modifier = Modifier
                        .background(Color(0xFF4EDEA3).copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        "ON TRACK",
                        fontFamily = boldfontFamily1,
                        fontSize = 10.sp,
                        color = Color(0xFF4EDEA3)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "${currencySymbol}4,280.00",
                fontFamily = boldfontFamily1,
                fontSize = 32.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            LinearProgressIndicator(
                progress = { 0.62f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = Color(0xFF4EDEA3),
                trackColor = Color.White.copy(alpha = 0.2f)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "62% of ${currencySymbol}6,850.00 limit",
                    fontFamily = regularfontFamily2,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
                Text(
                    "${currencySymbol}2,570.00 left",
                    fontFamily = regularfontFamily2,
                    fontSize = 12.sp,
                    color = Color.White
                )
            }
        }
    }
}


@Composable
fun CategorySection(onAddCategoryClick: () -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text("CATEGORY", fontFamily = boldfontFamily1, fontSize = 12.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val categories = listOf(
                CategoryItemData("Food", Icons.Default.Restaurant),
                CategoryItemData("Travel", Icons.Default.DirectionsRun),
                CategoryItemData("Salary", Icons.Default.DirectionsRun),
                CategoryItemData("Shop", Icons.Default.LocalMall),
                CategoryItemData("Home", Icons.Default.Home),
                CategoryItemData("New", Icons.Default.Add)
            )
            items(categories) { category ->
                Card(
                    modifier = Modifier.size(72.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    onClick = { if (category.name == "New") onAddCategoryClick() }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = null,
                            tint = Color(0xFF00327D),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(category.name, fontSize = 10.sp, fontFamily = regularfontFamily2)
                    }
                }
            }
        }
    }
}

@Composable
fun AddCategoryButton(onAddCategoryClick: () -> Unit) {
    Button(
        onClick = onAddCategoryClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00327D))
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add New Category", fontFamily = boldfontFamily1, fontSize = 16.sp)
        }
    }
}

@Composable
fun BudgetCategoriesHeader(onViewAllClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Categories", fontFamily = boldfontFamily1, fontSize = 18.sp)
        TextButton(onClick = onViewAllClick) {
            Text("VIEW ALL", fontFamily = boldfontFamily1, fontSize = 12.sp, color = Color(0xFF00327D))
        }
    }
}

@Composable
fun BudgetCategoryItem(category: BudgetCategory, currencySymbol: String = "$") {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF2F4F6)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(category.icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF00327D))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(category.name, fontFamily = boldfontFamily1, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { category.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = category.color,
                trackColor = Color(0xFFF2F4F6)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${currencySymbol}${category.spent}", fontFamily = boldfontFamily1, fontSize = 16.sp, color = Color(0xFF00327D))
                Text(
                    "${currencySymbol}${category.left} LEFT",
                    fontFamily = boldfontFamily1,
                    fontSize = 10.sp,
                    color = if (category.left < 50) Color.Red else Color.Gray
                )
            }
        }
    }
}

data class CategoryItemData(val name: String, val icon: ImageVector)
data class BudgetCategory(val name: String, val spent: Int, val left: Int, val progress: Float, val color: Color, val icon: ImageVector)

fun getBudgetCategories() = listOf(
    BudgetCategory("Utilities", 150, 100, 0.6f, Color.Red, Icons.Default.Restaurant),
    BudgetCategory("Health & Fitness", 120, 30, 0.8f, Color.Blue, Icons.Default.DirectionsRun),
    BudgetCategory("Clothing", 180, 60, 0.75f, Color.Gray, Icons.Default.LocalMall)
)
