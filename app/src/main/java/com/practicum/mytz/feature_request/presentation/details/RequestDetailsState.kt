package com.practicum.mytz.feature_request.presentation.details

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.core.request.domain.model.Request

data class RequestDetailsState(
    val request: Request? = null,
    val employees: List<Employee> = emptyList(),
    val isLoading: Boolean = true,
    val isExecutorDialogVisible: Boolean = false,
    val error: String? = null
)