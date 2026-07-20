package com.practicum.mytz.feature_employee.presentation.add_employee

sealed interface AddEmployeeEffect {
    data object NavigateBack : AddEmployeeEffect

    data class ShowMessage(val message: String) : AddEmployeeEffect
}