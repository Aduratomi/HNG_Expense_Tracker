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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.fontFamily1
import com.example.hngexpensetracker.components.regularfontFamily2

@Composable
fun NewCategoryScreen(
    onBackClick: () -> Unit = {},
    currencySymbol: String = "$"
) {
    var categoryName by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("0.00") }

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
                    text = "New Category",
                    fontFamily = boldfontFamily1,
                    fontSize = 20.sp,
                    color = Color(0xFF00327D)
                )
            }
        },
        bottomBar = {
            Button(
                onClick = { /* Save action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00327D))
            ) {
                Text(
                    text = "Save Up!",
                    fontFamily = boldfontFamily1,
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Category Name and Notes Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        "CATEGORY NAME",
                        fontFamily = boldfontFamily1,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .background(Color(0xFFF2F4F6), RoundedCornerShape(12.dp))
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                tint = Color.LightGray,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            BasicTextField(
                                value = categoryName,
                                onValueChange = { categoryName = it },
                                textStyle = TextStyle(
                                    fontFamily = regularfontFamily2,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                ),
                                decorationBox = { innerTextField ->
                                    if (categoryName.isEmpty()) {
                                        Text("John Doe", color = Color.LightGray, fontSize = 16.sp, fontFamily = regularfontFamily2)
                                    }
                                    innerTextField()
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Row {
                        Icon(
                            Icons.Default.Notes,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                "NOTES",
                                fontFamily = boldfontFamily1,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            BasicTextField(
                                value = notes,
                                onValueChange = { notes = it },
                                modifier = Modifier.height(80.dp),
                                textStyle = TextStyle(
                                    fontFamily = regularfontFamily2,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                ),
                                decorationBox = { innerTextField ->
                                    if (notes.isEmpty()) {
                                        Text("What was this for?", color = Color.LightGray, fontSize = 16.sp, fontFamily = regularfontFamily2)
                                    }
                                    innerTextField()
                                }
                            )
                        }
                    }
                }
            }

            // Category Budget Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    // USD Badge
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .clip(RoundedCornerShape(bottomStart = 16.dp, topEnd = 24.dp))
                            .background(Color(0xFF00327D))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("USD", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            "CATEGORY BUDGET",
                            fontFamily = boldfontFamily1,
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "$currencySymbol ",
                                fontFamily = boldfontFamily1,
                                fontSize = 48.sp,
                                color = Color.LightGray
                            )
                            BasicTextField(
                                value = budget,
                                onValueChange = { budget = it },
                                textStyle = TextStyle(
                                    fontFamily = fontFamily1,
                                    fontSize = 64.sp,
                                    color = Color(0xFF00327D),
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
