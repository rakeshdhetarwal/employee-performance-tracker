package com.example.smartemployee_tracker.ui.screens.employee

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// ✅ IMPORT CHECK
import com.example.smartemployee_tracker.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeMainContainer(onLogout: () -> Unit) {
    val navController = rememberNavController()

    // 1. Yahan naam update kar diye hain aapki Screen.kt ke hisab se
    val items = listOf(
        Triple("Home", Screen.EmployeeDashboard.route, Icons.Default.Dashboard),
        Triple("Tasks", Screen.MyTasks.route, Icons.AutoMirrored.Filled.List),
        Triple("Profile", Screen.EmpProfile.route, Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach { (label, route, icon) ->
                    NavigationBarItem(
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        selected = currentRoute == route,
                        onClick = {
                            if (currentRoute != route) {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // 2. NavHost mein bhi naam sahi kar diye hain
        NavHost(
            navController = navController,
            startDestination = Screen.EmployeeDashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.EmployeeDashboard.route) {
                EmployeeDashboardScreen(onLogout = onLogout)
            }
            composable(Screen.MyTasks.route) {
                MyTasksScreen()
            }
            composable(Screen.EmpProfile.route) {
                // ✅ Check karna ki aapki Profile file ka naam kya hai (EmployeeProfileScreen ya ProfileScreen)
                ProfileScreen(onLogout = onLogout)
            }
        }
    }
}