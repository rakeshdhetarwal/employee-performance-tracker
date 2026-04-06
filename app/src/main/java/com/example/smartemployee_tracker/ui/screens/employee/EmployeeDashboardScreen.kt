package com.example.smartemployee_tracker.ui.screens.employee

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDashboardScreen(onLogout: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Performance", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3949AB), // PRD Primary Color
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFAFAFA)) // PRD Light Gray Background
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // 1. Personal Rating Header (PRD Section 11)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Overall Rating", color = Color.Gray, fontSize = 14.sp)
                        Text("4.8/5.0", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF43A047))
                        Text("Keep it up, Rakesh!", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFA000), modifier = Modifier.size(48.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 2. My Assigned Tasks (PRD Section 5)
            Text("Pending Tasks", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3949AB))
            Spacer(modifier = Modifier.height(12.dp))

            EmployeeTaskCard("Fix Login Navigation", "Deadline: Today", "High")
            EmployeeTaskCard("Update Profile UI", "Deadline: 10 April", "Medium")

            Spacer(modifier = Modifier.height(30.dp))

            // 3. Quick Stats for Employee
            Text("Monthly Stats", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SmallInfoCard("Present", "22 Days", Modifier.weight(1f))
                SmallInfoCard("Tasks Done", "15", Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun EmployeeTaskCard(title: String, deadline: String, priority: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(deadline, fontSize = 12.sp, color = Color.Gray)
            }
            Badge(containerColor = if(priority == "High") Color(0xFFF44336) else Color(0xFF3949AB)) {
                Text(priority, color = Color.White, modifier = Modifier.padding(4.dp))
            }
        }
    }
}

@Composable
fun SmallInfoCard(label: String, value: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}