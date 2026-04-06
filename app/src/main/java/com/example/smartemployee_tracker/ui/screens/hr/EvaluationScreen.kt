package com.example.smartemployee_tracker.ui.screens.hr

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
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
fun EvaluationScreen(onBackClick: () -> Unit) {
    var qualityRating by remember { mutableIntStateOf(4) }
    var timelinessRating by remember { mutableIntStateOf(3) }
    var attendanceRating by remember { mutableIntStateOf(5) }
    var remarks by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Performance Review", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize()
        ) {
            Text("Evaluating: Rahul Verma", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("Department: Android Development", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(24.dp))

            // PRD Metrics
            RatingRow("Quality of Work", qualityRating) { qualityRating = it }
            RatingRow("Timeliness & Punctuality", timelinessRating) { timelinessRating = it }
            RatingRow("Attendance Score", attendanceRating) { attendanceRating = it }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = remarks,
                onValueChange = { remarks = it },
                label = { Text("Manager's Remarks") },
                placeholder = { Text("Write feedback here...") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onBackClick() }, // Abhi ke liye back bhej rahe hain
                modifier = Modifier.fillMaxWidth().height(55.dp),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("SUBMIT EVALUATION", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// @Composable LAGANA ZAROORI THA (Fixed Error)
@Composable
fun RatingRow(label: String, rating: Int, onRatingChange: (Int) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, fontWeight = FontWeight.Medium, fontSize = 16.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            repeat(5) { index ->
                val isSelected = index < rating
                IconButton(
                    onClick = { onRatingChange(index + 1) },
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = if (isSelected) Icons.Default.Star else Icons.Outlined.StarBorder,
                        contentDescription = null,
                        tint = if (isSelected) Color(0xFFFFA000) else Color.Gray,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text("$rating/5", fontWeight = FontWeight.Bold, color = Color.Gray)
        }
    }
}