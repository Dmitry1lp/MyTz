package com.practicum.mytz.feature_reports.domain.model

import com.practicum.mytz.core.request.domain.model.RequestStatus

data class StatusReport(
    val status: RequestStatus,
    val count: Int
)
