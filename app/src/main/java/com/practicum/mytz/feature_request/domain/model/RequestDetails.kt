package com.practicum.mytz.feature_request.domain.model

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.core.request.domain.model.Request

data class RequestDetails(
    val request: Request,
    val author: Employee,
    val executor: Employee
)
