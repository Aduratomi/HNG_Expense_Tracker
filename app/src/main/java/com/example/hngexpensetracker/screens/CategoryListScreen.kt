package com.example.hngexpensetracker.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.regularfontFamily2

@Composable
fun CategoryListScreen(
    onBackClick: () -> Unit = {},
    onCreateNewCategoryClick: () -> Unit = {},
    currencySymbol: String = "$"
) {
    val categories = listOf(
        BudgetCategory("Utilities", 150, 100, 0.6f, Color.Red, Icons.Default.Restaurant),
        BudgetCategory("Entertainment", 200, 100, 0.4f, Color(0xFF00327D), Icons.Default.DirectionsRun),
        BudgetCategory("Groceries", 250, 75, 0.5f, Color(0xFF00327D), Icons.Default.LocalGroceryStore),
        BudgetCategory("Transportation", 100, 50, 0.7f, Color.Red, Icons.Default.Restaurant),
        BudgetCategory("Health & Fitness", 120, 30, 0.8f, Color(0xFF00327D), Icons.Default.DirectionsRun),
        BudgetCategory("Clothing", 180, 60, 0.75f, Color(0xFF00327D), Icons.Default.LocalMall)
    )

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
                    text = "Categories",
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categories) { category ->
                BudgetCategoryItem(category, currencySymbol)
            }

            item {
                CreateNewCategoryDashedCard(onClick = onCreateNewCategoryClick)
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun CreateNewCategoryDashedCard(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .drawBehind {
                drawRoundRect(
                    color = Color.LightGray,
                    style = Stroke(
                        width = 2.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    ),
                    cornerRadius = CornerRadius(24.dp.toPx())
                )
            }
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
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
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "Create New Category",
                fontFamily = boldfontFamily1,
                fontSize = 16.sp,
                color = Color.Black
            )
        }
    }
}
