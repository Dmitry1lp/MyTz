package com.practicum.mytz.feature_request.domain.filter

import com.practicum.mytz.core.request.domain.model.RequestStatus

data class RequestFilter(
    val status: RequestStatus? = null,
    val executorId: Long? = null,
    val department: String? = null,
    val overdueOnly: Boolean = false,
    val sortByDeadline: Boolean = false
)
