package com.practicum.mytz.feature_reports.data.mapper

import com.practicum.mytz.core.database.entity.StatusReportEntity
import com.practicum.mytz.feature_reports.domain.model.StatusReport

fun StatusReportEntity.toDomain() =
    StatusReport(
        status = status,
        count = count
    )