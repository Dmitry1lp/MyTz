package com.practicum.mytz.feature_employee.presentation.state

sealed interface EmployeeEffect {

    data class ShowMessage(val message: String) : EmployeeEffect

    data object NavigateBack : EmployeeEffect
}