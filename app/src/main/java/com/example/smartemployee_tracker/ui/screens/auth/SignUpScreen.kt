package com.example.smartemployee_tracker.ui.screens.auth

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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Reusable component import
import com.example.smartemployee_tracker.ui.screens.CustomInputField

@Composable
fun SignUpScreen(
    onNavigateBackToLogin: () -> Unit,
    onSignUpComplete: (String) -> Unit
) {
    var isHrMode by remember { mutableStateOf(true) }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var companyDetail by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        // Title Section
        Text(
            text = "Create Account",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Fill in the details to get started",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Role Selection (Rounded Chips)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            FilterChip(
                selected = isHrMode,
                onClick = { isHrMode = true },
                label = { Text("Admin / HR") },
                shape = RoundedCornerShape(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            FilterChip(
                selected = !isHrMode,
                onClick = { isHrMode = false },
                label = { Text("Employee") },
                shape = RoundedCornerShape(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- ROUNDED INPUT FIELDS ---
        CustomInputField(
            value = name,
            onValueChange = { name = it },
            label = "Full Name",
            leadingIcon = Icons.Default.Person
        )

        CustomInputField(
            value = phone,
            onValueChange = { phone = it },
            label = "Phone Number",
            leadingIcon = Icons.Default.Phone
        )

        CustomInputField(
            value = companyDetail,
            onValueChange = { companyDetail = it },
            label = if (isHrMode) "Company Name" else "Company Join Code",
            leadingIcon = if (isHrMode) Icons.Default.Business else Icons.Default.VpnKey
        )

        CustomInputField(
            value = email,
            onValueChange = { email = it },
            label = "Email Address",
            leadingIcon = Icons.Default.Email
        )

        CustomInputField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            leadingIcon = Icons.Default.Lock,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Large Rounded Button
        Button(
            onClick = { onSignUpComplete(if (isHrMode) "HR" else "EMPLOYEE") },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(30.dp), // Ekdum round button
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(
                text = "SIGN UP",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onNavigateBackToLogin) {
            Text(
                text = "Already have an account? Login",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}