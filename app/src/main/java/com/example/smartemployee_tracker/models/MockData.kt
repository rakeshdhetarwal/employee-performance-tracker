package com.example.smartemployee_tracker.models // APNA PACKAGE NAME DALNA

data class Employee(
    val id: String,
    val name: String,
    val role: String,
    val department: String,
    val rating: Double
)

val dummyEmployees = listOf(
    Employee("1", "Rahul Verma", "Android Dev", "Engineering", 4.5),
    Employee("2", "Priya Sharma", "UI/UX Designer", "Design", 4.8),
    Employee("3", "Amit Patel", "HR Manager", "Human Resources", 4.2),
    Employee("4", "Neha Gupta", "QA Tester", "Engineering", 3.9)
)