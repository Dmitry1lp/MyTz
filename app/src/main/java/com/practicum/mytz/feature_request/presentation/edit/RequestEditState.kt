package com.practicum.mytz.feature_request.presentation.edit

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.core.request.domain.model.Request

data class RequestEditState(
    val request: Request? = null,
    val description: String = "",
    val deadline: String = "",
    val employees: List<Employee> = emptyList(),
    val selectedExecutorId: Long? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)
