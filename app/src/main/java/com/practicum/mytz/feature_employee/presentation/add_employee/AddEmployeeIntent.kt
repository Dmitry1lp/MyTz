package com.practicum.mytz.feature_employee.presentation.add_employee

sealed interface AddEmployeeIntent {
    data class FullNameChanged(val value: String) : AddEmployeeIntent

    data class DepartmentChanged(val value: String) : AddEmployeeIntent

    data class PositionChanged(val value: String) : AddEmployeeIntent

    data object SaveClicked : AddEmployeeIntent
}