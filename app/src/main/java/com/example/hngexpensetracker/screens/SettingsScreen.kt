package com.example.hngexpensetracker.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.R
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily2
import com.example.hngexpensetracker.components.regularfontFamily2

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentCurrency: String,
    onCurrencyChange: (String) -> Unit
) {
    var showCurrencyPicker by remember { mutableStateOf(false) }
    var biometricsEnabled by remember { mutableStateOf(true) }

    val currencies = listOf(
        "USD ($)" to "$",
        "EUR (€)" to "€",
        "GBP (£)" to "£",
        "NGN (₦)" to "₦",
        "JPY (¥)" to "¥"
    )

    Scaffold(
        containerColor = Color(0xFFF8F9FB),
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
                ProfileSection()
            }

            item {
                SectionHeader("SECURITY & SETTINGS")
                SettingsCard {
                    ToggleRow(
                        icon = Icons.Outlined.Fingerprint,
                        title = "Biometrics",
                        subtitle = "Face ID & Touch ID enabled",
                        checked = biometricsEnabled,
                        onCheckedChange = { biometricsEnabled = it }
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF2F4F6))
                    NavigationRow(
                        icon = Icons.Outlined.Lock,
                        title = "User Password",
                        subtitle = "Last updated 5 days ago",
                        onClick = {}
                    )
                }
            }

            item {
                SectionHeader("PREFERENCES")
                SettingsCard {
                    ValueRow(
                        icon = Icons.Outlined.Payments,
                        title = "Currency",
                        value = currentCurrency,
                        onClick = { showCurrencyPicker = true }
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF2F4F6))
                    ValueRow(
                        icon = Icons.Outlined.Language,
                        title = "Language",
                        value = "English (US)",
                        onClick = {}
                    )
                    Divider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFF2F4F6))
                    NavigationRow(
                        icon = Icons.Outlined.QuestionAnswer,
                        title = "Help Center",
                        subtitle = "FAQs and direct support",
                        onClick = {}
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { /* Sign Out */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFE9E9),
                        contentColor = Color(0xFFD32F2F)
                    )
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sign Out", fontFamily = boldfontFamily1, fontSize = 16.sp)
                    }
                }
            }

            item {
                Text(
                    "SOVEREIGN LEDGER V1.0.0",
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    fontFamily = regularfontFamily2,
                    fontSize = 10.sp,
                    color = Color.LightGray
                )
            }
        }
    }

    if (showCurrencyPicker) {
        AlertDialog(
            onDismissRequest = { showCurrencyPicker = false },
            title = { Text("Select Currency", fontFamily = boldfontFamily1) },
            text = {
                Column {
                    currencies.forEach { (name, symbol) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onCurrencyChange(name)
                                    showCurrencyPicker = false
                                }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = currentCurrency == name,
                                onClick = {
                                    onCurrencyChange(name)
                                    showCurrencyPicker = false
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(name, fontFamily = regularfontFamily2)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCurrencyPicker = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ProfileSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.download),
                contentDescription = null,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Alexander Sterling", fontFamily = boldfontFamily1, fontSize = 18.sp)
                Box(
                    modifier = Modifier
                        .background(Color(0xFFD6E3FF), RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("IRONWORKER", fontFamily = boldfontFamily1, fontSize = 10.sp, color = Color(0xFF00327D))
                }
            }
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = Color.LightGray
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        title,
        fontFamily = fontFamily2,
        fontSize = 10.sp,
        color = Color.Gray,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        content = content
    )
}

@Composable
fun ToggleRow(icon: ImageVector, title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.padding(16.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBox(icon)
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontFamily = boldfontFamily1, fontSize = 14.sp)
            Text(subtitle, fontFamily = regularfontFamily2, fontSize = 12.sp, color = Color.Gray)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF4EDEA3))
        )
    }
}

@Composable
fun NavigationRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.clickable { onClick() }.padding(16.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBox(icon)
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontFamily = boldfontFamily1, fontSize = 14.sp)
            Text(subtitle, fontFamily = regularfontFamily2, fontSize = 12.sp, color = Color.Gray)
        }
        Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.LightGray)
    }
}

@Composable
fun ValueRow(icon: ImageVector, title: String, value: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.clickable { onClick() }.padding(16.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBox(icon)
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontFamily = boldfontFamily1, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(value, fontFamily = regularfontFamily2, fontSize = 14.sp, color = Color.Gray)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.LightGray)
    }
}

@Composable
fun IconBox(icon: ImageVector) {
    Box(
        modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF2F4F6)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color(0xFF00327D))
    }
}
