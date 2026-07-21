package com.practicum.mytz.feature_reports.presentation.state

import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.feature_reports.domain.model.StatusReport

data class ReportState(
    val statusReports: List<StatusReport> = emptyList(),
    val overdueRequestsCount: Int = 0,
    val completedByEmployees: List<EmployeeCompletedReportEntity> = emptyList()
)
