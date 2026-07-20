package com.practicum.mytz.core.database.entity

import com.practicum.mytz.core.request.domain.model.RequestStatus

data class StatusReportEntity(
    val status: RequestStatus,
    val count: Int
)
