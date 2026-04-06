package com.example.smartemployee_tracker.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.smartemployee_tracker.ui.screens.CustomInputField

@Composable
fun LoginScreen(onLoginClick: (String) -> Unit, onSignUpClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isHr by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("EPT", fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        Text("Measure what matters", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        // HR/Employee Switch
        Row {
            FilterChip(selected = isHr, onClick = { isHr = true }, label = { Text("Admin / HR") })
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(selected = !isHr, onClick = { isHr = false }, label = { Text("Employee") })
        }

        Spacer(modifier = Modifier.height(20.dp))

        CustomInputField(email, { email = it }, "Email Address", Icons.Default.Email)
        CustomInputField(password, { password = it }, "Password", Icons.Default.Lock, PasswordVisualTransformation())

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { onLoginClick(if (isHr) "HR" else "EMPLOYEE") },
            modifier = Modifier.fillMaxWidth().height(55.dp),
            shape = RoundedCornerShape(30.dp) // Round Button
        ) {
            Text("LOGIN", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        TextButton(onClick = onSignUpClick) {
            Text("Don't have an account? Sign Up")
        }

        // OR Section with Social Icons
        Spacer(modifier = Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Divider(modifier = Modifier.weight(1f))
            Text("  OR  ", color = Color.Gray, fontSize = 12.sp)
            Divider(modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // Inhe Icons se replace kar sakte ho baad mein
            OutlinedIconButton(onClick = {}, modifier = Modifier.size(50.dp)) {
                Icon(Icons.Default.AccountCircle, "Google", tint = Color(0xFFDB4437))
            }
            OutlinedIconButton(onClick = {}, modifier = Modifier.size(50.dp)) {
                Icon(Icons.Default.Facebook, "Facebook", tint = Color(0xFF4267B2))
            }
        }
    }
}