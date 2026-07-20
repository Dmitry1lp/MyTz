package com.practicum.mytz.feature_reports.presentation.state

import com.practicum.mytz.feature_reports.domain.model.StatusReport

data class ReportState(
    val statusReports: List<StatusReport> = emptyList()
)
