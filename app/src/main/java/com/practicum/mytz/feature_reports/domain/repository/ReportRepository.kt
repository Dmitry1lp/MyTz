package com.practicum.mytz.feature_reports.domain.repository

import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.feature_reports.domain.model.StatusReport
import kotlinx.coroutines.flow.Flow

interface ReportRepository {
    fun getStatusReport(): Flow<List<StatusReport>>

    suspend fun getOverdueRequestsCount(): Int

    fun getCompletedRequestsByEmployees(): Flow<List<EmployeeCompletedReportEntity>>
}