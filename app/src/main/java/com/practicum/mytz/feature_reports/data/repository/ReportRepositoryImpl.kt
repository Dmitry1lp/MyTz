package com.practicum.mytz.feature_reports.data.repository

import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.feature_reports.domain.repository.ReportRepository
import com.practicum.mytz.feature_reports.domain.model.StatusReport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReportRepositoryImpl(
    private val dao: RequestDao
) : ReportRepository {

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