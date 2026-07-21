package com.practicum.mytz.feature_reports.data.repository

import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.feature_reports.domain.repository.ReportRepository
import com.practicum.mytz.feature_reports.domain.model.StatusReport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class ReportRepositoryImpl(
    private val dao: RequestDao
) : ReportRepository {

    override suspend fun getOverdueRequestsCount(): Int {
        return dao.getOverdueRequestsCount(LocalDate.now())
    }

    override fun getCompletedRequestsByEmployees(): Flow<List<EmployeeCompletedReportEntity>> {
        return dao.getCompletedRequestsByEmployees()
    }

    override fun getStatusReport(): Flow<List<StatusReport>> {
        return dao.getStatusReport()
            .map { list ->
                list.map {
                    StatusReport(
                        status = it.status,
                        count = it.count
                    )
                }
            }
    }
}