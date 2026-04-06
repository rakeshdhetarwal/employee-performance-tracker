package com.example.smartemployee_tracker.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")

    // HR Routes
    object HRDashboard : Screen("hr_dashboard")
    object EmployeeList : Screen("employee_list")
    object HRProfile : Screen("hr_profile") // HR ki alag profile

    // Employee Routes
    object EmployeeDashboard : Screen("employee_dashboard")
    object MyTasks : Screen("my_tasks")
    object EmpProfile : Screen("emp_profile") // Employee ki alag profile
}