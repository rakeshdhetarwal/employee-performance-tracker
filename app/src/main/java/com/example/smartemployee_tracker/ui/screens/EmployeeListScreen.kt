package com.example.smartemployee_tracker.ui.screens.hr

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun EmployeeListScreen(onBackClick: () -> Unit, onAddEmployeeClick: () -> Unit, onEmployeeClick: (String) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }

    // Dummy List for UI Demo
    val dummyEmployees = listOf("Rahul Verma", "Sneha Rao", "Amit Singh", "Priya Das")

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Manage Staff", fontWeight = FontWeight.Bold) })
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddEmployeeClick,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Add") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search by name or ID...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                leadingIcon = { Icon(Icons.Default.Search, null) }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("All Employees (${dummyEmployees.size})", fontWeight = FontWeight.Bold, color = Color.Gray)

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 10.dp)) {
                items(dummyEmployees) { name ->
                    EmployeeItem(name, "Android Developer", "IT")
                }
            }
        }
    }
}

@Composable
fun EmployeeItem(name: String, role: String, dept: String) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Placeholder Image
            Surface(modifier = Modifier.size(50.dp), shape = RoundedCornerShape(25.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) { Text(name.take(1), fontWeight = FontWeight.Bold) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("$role | $dept", fontSize = 13.sp, color = Color.Gray)
            }
            IconButton(onClick = { /* Go to Detail */ }) {
                Icon(Icons.Default.ChevronRight, null, tint = Color.Gray)
            }
        }
    }
}