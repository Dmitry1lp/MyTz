package com.practicum.mytz.feature_employee.presentation.add_employee

data class AddEmployeeState(
    val fullName: String = "",
    val department: String = "",
    val position: String = "",
    val isLoading: Boolean = false
)