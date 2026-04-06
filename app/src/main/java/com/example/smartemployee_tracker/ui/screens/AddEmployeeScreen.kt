package com.example.smartemployee_tracker.ui.screens.hr

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartemployee_tracker.ui.screens.CustomInputField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEmployeeScreen(onBackClick: () -> Unit, onSaveClick: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var empId by remember { mutableStateOf("") }
    var dept by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add New Employee", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, null) }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Employee Details", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))

            CustomInputField(name, { name = it }, "Full Name", Icons.Default.Person)
            CustomInputField(empId, { empId = it }, "Employee ID (e.g. EMP101)", Icons.Default.Badge)
            CustomInputField(dept, { dept = it }, "Department (e.g. IT, HR, Sales)", Icons.Default.Business)
            CustomInputField(role, { role = it }, "Designation (e.g. Developer)", Icons.Default.Work)
            CustomInputField(phone, { phone = it }, "Contact Number", Icons.Default.Phone)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onSaveClick(name, role, dept) },
                modifier = Modifier.fillMaxWidth().height(55.dp),
                shape = RoundedCornerShape(30.dp)
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("SAVE EMPLOYEE", fontWeight = FontWeight.Bold)
            }
        }
    }
}