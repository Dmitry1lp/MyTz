package com.practicum.mytz.feature_request.presentation.filter

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_request.domain.filter.RequestFilter

data class FilterState(
    val employees: List<Employee> = emptyList(),
    val departments: List<String> = emptyList(),
    val filter: RequestFilter = RequestFilter(),
    val isVisible: Boolean = false,
)