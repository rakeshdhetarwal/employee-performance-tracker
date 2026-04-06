package com.example.smartemployee_tracker.ui.screens.employee

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.* // Ye saare Material 3 components ke liye hai
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class) // Badge aur Card ke liye zaroori hai
@Composable
fun MyTasksScreen() {
    // Scroll state taaki screen scroll ho sake
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Text(
            text = "My Work List",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3949AB)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Task Card 1
        TaskActionCard(
            title = "API Integration for Login",
            deadline = "15 April 2026",
            priority = "High",
            description = "Complete the firebase auth integration with the new rounded UI components."
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Task Card 2 (Demo ke liye ek aur task)
        TaskActionCard(
            title = "UI Refinement",
            deadline = "18 April 2026",
            priority = "Medium",
            description = "Fix the padding and alignment issues in the Employee Dashboard."
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskActionCard(title: String, deadline: String, priority: String, description: String) {
    // Local state for status change
    var status by remember { mutableStateOf("In Progress") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Status Badge
                Surface(
                    color = Color(0xFF3949AB).copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = status,
                        color = Color(0xFF3949AB),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = priority,
                    color = if(priority == "High") Color.Red else Color(0xFFFFA000),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(text = description, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Deadline: $deadline", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color.DarkGray)

            Spacer(modifier = Modifier.height(20.dp))

            // Buttons Row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { status = "Completed" },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF43A047))
                ) {
                    Text("Mark Done", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { /* Open comment dialog */ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Add Note", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}