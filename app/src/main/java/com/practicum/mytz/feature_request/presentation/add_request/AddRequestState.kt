package com.practicum.mytz.feature_request.presentation.add_request

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.core.request.domain.model.RequestStatus

data class AddRequestState(
    val number: String = "",
    val description: String = "",
    val authorId: Long? = null,
    val executorId: Long? = null,
    val deadline: String = "",
    val status: RequestStatus = RequestStatus.NEW,
    val employees: List<Employee> = emptyList(),
    val isLoading: Boolean = false
)
