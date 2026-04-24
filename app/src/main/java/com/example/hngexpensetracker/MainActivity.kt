package com.example.hngexpensetracker

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.example.hngexpensetracker.screens.DashboardScreen
import com.example.hngexpensetracker.screens.LedgerScreen
import com.example.hngexpensetracker.screens.NewCategoryScreen
import com.example.hngexpensetracker.screens.CategoryListScreen
import com.example.hngexpensetracker.screens.SecurityScreen
import com.example.hngexpensetracker.ui.theme.HNGExpenseTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HNGExpenseTrackerTheme {
                val context = LocalContext.current
                var hasCameraPermission by remember {
                    mutableStateOf(
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    )
                }

                val launcher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission(),
                    onResult = { granted ->
                        hasCameraPermission = granted
                    }
                )

                LaunchedEffect(Unit) {
                    if (!hasCameraPermission) {
                        launcher.launch(Manifest.permission.CAMERA)
                    }
                }

                var currentScreen by remember { mutableStateOf("security") }
                var currentCurrency by remember { mutableStateOf("USD ($)") }
                val currencySymbol = currentCurrency.substringAfter('(').substringBefore(')')

                if (hasCameraPermission) {
                    when (currentScreen) {
                        "security" -> {
                            SecurityScreen(
                                onVerificationComplete = {
                                    currentScreen = "dashboard"
                                }
                            )
                        }
                        "dashboard" -> {
                            DashboardScreen(
                                currentCurrency = currentCurrency,
                                onCurrencyChange = { currentCurrency = it },
                                onViewAllClick = {
                                    currentScreen = "ledger"
                                },
                                onViewAllCategoriesClick = {
                                    currentScreen = "category_list"
                                },
                                onAddCategoryClick = {
                                    currentScreen = "new_category"
                                }
                            )
                        }
                        "ledger" -> {
                            LedgerScreen(
                                onBackClick = {
                                    currentScreen = "dashboard"
                                },
                                currencySymbol = currencySymbol
                            )
                        }
                        "new_category" -> {
                            NewCategoryScreen(
                                onBackClick = {
                                    currentScreen = "dashboard"
                                },
                                currencySymbol = currencySymbol
                            )
                        }
                        "category_list" -> {
                            CategoryListScreen(
                                onBackClick = {
                                    currentScreen = "dashboard"
                                },
                                onCreateNewCategoryClick = {
                                    currentScreen = "new_category"
                                },
                                currencySymbol = currencySymbol
                            )
                        }
                    }
                }
            }
        }
    }
}
