package com.practicum.mytz.feature_employee.presentation.state

import com.practicum.mytz.core.employee.domain.model.Employee

data class EmployeeState(
    val employees: List<Employee> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
