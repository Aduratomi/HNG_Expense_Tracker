package com.example.hngexpensetracker.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.CenterFocusWeak
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.PostAdd
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.keepScreenOn
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.components.AllocationItem
import com.example.hngexpensetracker.components.AllocationsItem
import com.example.hngexpensetracker.components.AllocationsRow
import com.example.hngexpensetracker.components.CustomTopBar
import com.example.hngexpensetracker.components.DashboardCard
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily2
import com.example.hngexpensetracker.data.MockData
import com.example.hngexpensetracker.screens.BudgetScreen
import com.example.hngexpensetracker.screens.InsightsScreen
import com.example.hngexpensetracker.screens.SettingsScreen

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon
)

@Composable
fun DashboardScreen (
    currentCurrency: String = "USD ($)",
    onCurrencyChange: (String) -> Unit = {},
    onViewAllClick: () -> Unit = {},
    onViewAllCategoriesClick: () -> Unit = {},
    onAddCategoryClick: () -> Unit = {},
    modifier: Modifier = Modifier
){

    val transactions = MockData.getTransactions().take(3)
    var selectedItem by remember { mutableIntStateOf(0) }
    var isExpanded by remember { mutableStateOf(false) }

    val currencySymbol = currentCurrency.substringAfter('(').substringBefore(')')

    val navItems = listOf(
        BottomNavItem("OVERVIEW", Icons.Default.GridView),
        BottomNavItem("BUDGETS", Icons.Outlined.AccountBalanceWallet),
        BottomNavItem("INSIGHTS", Icons.Outlined.AutoGraph),
        BottomNavItem("SETTINGS", Icons.Outlined.Settings)
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .keepScreenOn(),
        topBar = {
            CustomTopBar(
                title = if (selectedItem == 1) "Sovereign Ledger" else "Aduratomi"
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                navItems.forEachIndexed { index, item ->
                    val isSelected = selectedItem == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedItem = index },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.icon,
                                contentDescription = item.label,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontFamily = if (isSelected) boldfontFamily1 else fontFamily2,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                letterSpacing = 0.5.sp
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF00327D),
                            selectedTextColor = Color(0xFF00327D),
                            unselectedIconColor = Color(0xFF8E9199),
                            unselectedTextColor = Color(0xFF8E9199),
                            indicatorColor = Color(0xFFD6E3FF)
                        )
                    )
                }
            }
        },
        floatingActionButton = {
            if (selectedItem == 0) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    AnimatedVisibility(
                        visible = isExpanded,
                        enter = fadeIn() + expandHorizontally(),
                        exit = fadeOut() + shrinkHorizontally()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            FloatingActionButton(
                                onClick = { /* TODO */ },
                                containerColor = Color.White,
                                contentColor = Color(0xFF00327D),
                                shape = RoundedCornerShape(12.dp),
                                elevation = FloatingActionButtonDefaults.elevation(4.dp),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(Icons.Outlined.Edit, contentDescription = "Edit", modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            FloatingActionButton(
                                onClick = { /* TODO */ },
                                containerColor = Color.White,
                                contentColor = Color(0xFF00327D),
                                shape = RoundedCornerShape(12.dp),
                                elevation = FloatingActionButtonDefaults.elevation(4.dp),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(Icons.Outlined.CenterFocusWeak, contentDescription = "Scan", modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            FloatingActionButton(
                                onClick = { /* TODO */ },
                                containerColor = Color.White,
                                contentColor = Color(0xFF00327D),
                                shape = RoundedCornerShape(12.dp),
                                elevation = FloatingActionButtonDefaults.elevation(4.dp),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(Icons.Outlined.PostAdd, contentDescription = "Post", modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                        }
                    }
                    FloatingActionButton(
                        onClick = { isExpanded = !isExpanded },
                        containerColor = Color(0xFF00327D),
                        contentColor = Color.White,
                        shape = RoundedCornerShape(16.dp),
                        elevation = FloatingActionButtonDefaults.elevation(8.dp),
                        modifier = Modifier.size(60.dp)
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.Close else Icons.Default.Add,
                            contentDescription = "Expand",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }

    ) { padding ->
        when (selectedItem) {
            0 -> {
                LazyColumn(
                    modifier
                        .padding(padding)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp)
                ) {
                    item { DashboardCard(currencySymbol = currencySymbol) }
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Allocations",
                                fontFamily = boldfontFamily1,
                                fontSize = 20.sp,
                                lineHeight = 28.sp,
                            )
                            TextButton(onClick = onViewAllClick) {
                                Text(
                                    "View All",
                                    fontFamily = fontFamily2,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    color = Color(0xFF00327D)
                                )
                            }
                        }
                    }
                    item { AllocationsRow(currencySymbol = currencySymbol) }
                    items(transactions) {
                        AllocationsItem(
                            allocation = it
                        )
                    }
                }
            }
            1 -> {
                Box(modifier = Modifier.padding(padding)) {
                    BudgetScreen(
                        currencySymbol = currencySymbol,
                        onViewAllClick = onViewAllCategoriesClick,
                        onAddCategoryClick = onAddCategoryClick
                    )
                }
            }
            2 -> {
                Box(modifier = Modifier.padding(padding)) {
                    InsightsScreen()
                }
            }
            3 -> {
                Box(modifier = Modifier.padding(padding)) {
                    SettingsScreen(
                        currentCurrency = currentCurrency,
                        onCurrencyChange = onCurrencyChange
                    )
                }
            }
            else -> {}
        }
    }
}
