package com.practicum.mytz.feature_employee.presentation.state

import com.practicum.mytz.core.employee.domain.model.Employee

sealed interface EmployeeIntent {

    data object LoadEmployees : EmployeeIntent

    data class SearchChanged(val query: String) : EmployeeIntent

    data class SaveEmployee(val employee: Employee) : EmployeeIntent

    data class DeleteEmployee(val employee: Employee) : EmployeeIntent
}