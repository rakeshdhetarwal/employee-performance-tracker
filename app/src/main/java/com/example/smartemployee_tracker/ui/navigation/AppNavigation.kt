package com.example.smartemployee_tracker.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// ✅ IMPORT CHECK: Ye folder paths aapke project ke hisab se sahi hone chahiye
import com.example.smartemployee_tracker.ui.screens.auth.LoginScreen
import com.example.smartemployee_tracker.ui.screens.auth.SignUpScreen
import com.example.smartemployee_tracker.ui.screens.hr.* // HR folder ki saari files
import com.example.smartemployee_tracker.ui.screens.employee.* // Employee folder ki saari files
import com.example.smartemployee_tracker.ui.screens.employee.ProfileScreen // Agar Profile alag hai

data class NavItem(val label: String, val route: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    // 1. HR Bottom Navigation Items
    val hrItems = listOf(
        NavItem("Home", "hr_dashboard", Icons.Default.Home),
        NavItem("Staff", "employee_list", Icons.Default.Groups),
        NavItem("Analytics", "analytics", Icons.Default.BarChart),
        NavItem("Profile", "profile", Icons.Default.Person)
    )

    // 2. Employee Bottom Navigation Items
    val employeeItems = listOf(
        NavItem("Home", "employee_dashboard", Icons.Default.Dashboard),
        NavItem("Tasks", "my_tasks", Icons.Default.List),
        NavItem("Profile", "profile", Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            val showBottomBar = currentDestination?.route !in listOf("login", "signup")
            if (showBottomBar) {
                NavigationBar {
                    // Current route ke hisab se decide hoga ki HR items dikhane hain ya Employee
                    val isEmployeeRoute = currentDestination?.route?.contains("employee") == true ||
                            currentDestination?.route == "my_tasks"

                    val itemsToDisplay = if (isEmployeeRoute) employeeItems else hrItems

                    itemsToDisplay.forEach { item ->
                        val isSelected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
        ) {
            // --- AUTH ---
            composable("login") {
                LoginScreen(
                    onLoginClick = { role ->
                        // Role check karke navigate
                        if (role == "HR") {
                            navController.navigate("hr_dashboard") { popUpTo("login") { inclusive = true } }
                        } else {
                            navController.navigate("employee_dashboard") { popUpTo("login") { inclusive = true } }
                        }
                    },
                    onSignUpClick = { navController.navigate("signup") }
                )
            }
            composable("signup") {
                SignUpScreen(
                    onNavigateBackToLogin = { navController.popBackStack() },
                    onSignUpComplete = { role ->
                        if (role == "HR") {
                            navController.navigate("hr_dashboard") { popUpTo("signup") { inclusive = true } }
                        } else {
                            navController.navigate("employee_dashboard") { popUpTo("signup") { inclusive = true } }
                        }
                    }
                )
            }

            // --- HR SCREENS ---
            composable("hr_dashboard") {
                DashboardScreen(onNavigateToEmployees = { navController.navigate("employee_list") })
            }
            composable("employee_list") {
                EmployeeListScreen(
                    onBackClick = { navController.popBackStack() },
                    onAddEmployeeClick = { navController.navigate("add_employee") },
                    onEmployeeClick = { navController.navigate("evaluation") }
                )
            }
            composable("add_employee") {
                AddEmployeeScreen(onBackClick = { navController.popBackStack() }, onSaveClick = { _,_,_ -> navController.popBackStack() })
            }
            composable("analytics") { AnalyticsScreen() }
            composable("evaluation") { EvaluationScreen(onBackClick = { navController.popBackStack() }) }

            // --- EMPLOYEE SCREENS ---
            composable("employee_dashboard") {
                EmployeeDashboardScreen(onLogout = { navController.navigate("login") { popUpTo(0) } })
            }
            composable("my_tasks") {
                MyTasksScreen() // Ye screen aapne pehle banayi thi
            }
            composable("profile") {
                ProfileScreen(onLogout = { navController.navigate("login") { popUpTo(0) } })
            }
        }
    }
}