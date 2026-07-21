package com.practicum.mytz.feature_reports.domain.interactor

import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.feature_reports.domain.repository.ReportRepository
import kotlinx.coroutines.flow.Flow

class ReportInteractor(
    private val repository: ReportRepository
) {
    fun getStatusReport() = repository.getStatusReport()

    suspend fun getOverdueRequestsCount(): Int {
        return repository.getOverdueRequestsCount()
    }

    fun getCompletedRequestsByEmployees(): Flow<List<EmployeeCompletedReportEntity>> {
        return repository.getCompletedRequestsByEmployees()
    }

}