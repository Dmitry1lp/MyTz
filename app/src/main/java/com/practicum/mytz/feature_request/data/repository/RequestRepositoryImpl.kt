package com.practicum.mytz.feature_request.data.repository

import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.core.request.domain.model.RequestStatus
import com.practicum.mytz.feature_request.data.mapper.toDomain
import com.practicum.mytz.feature_request.data.mapper.toEntity
import com.practicum.mytz.feature_request.domain.filter.RequestFilter
import com.practicum.mytz.feature_request.domain.repository.RequestRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class RequestRepositoryImpl(private val dao: RequestDao) : RequestRepository {

    override fun getRequests(): Flow<List<Request>> {
        return dao.getRequests()
            .map { requests ->
                requests.map {
                    it.toDomain()
                }
            }
    }

    override fun getRequestsByExecutor(executorId: Long): Flow<List<Request>> {
        return dao.getRequestsByExecutor(executorId)
            .map { requests ->
                requests.map {
                    it.toDomain()
                }
            }
    }

    override fun getExecutorRequestsByStatus(
        executorId: Long,
        status: RequestStatus
    ): Flow<List<Request>> {
        return dao.getExecutorRequestsByStatus(executorId, status)
            .map { requests ->
                requests.map {
                    it.toDomain()
                }
            }
    }

    override fun getRequestsByStatus(status: RequestStatus): Flow<List<Request>> {
        return dao.getRequestsByStatus(status)
            .map { list ->
                list.map { it.toDomain() }
            }
    }

    override fun getOverdueRequests(): Flow<List<Request>> {
        return dao.getOverdueRequests(LocalDate.now())
            .map { list ->
                list.map { it.toDomain() }
            }
    }

    override fun getOverdueExecutorRequests(executorId: Long): Flow<List<Request>> {
        return dao.getOverdueExecutorRequests(
            executorId,
            RequestStatus.IN_PROGRESS,
            LocalDate.now()
        ).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getRequestsByDepartment(department: String): Flow<List<Request>> {
        return dao.getRequestsByDepartment(department)
            .map { list ->
                list.map {
                    it.toDomain()
                }
            }
    }

    override suspend fun getFilteredRequests(
        filter: RequestFilter,
        limit: Int,
        offset: Int
    ): List<Request> {
        return dao.getFilteredRequests(
            status = filter.status,
            executorId = filter.executorId,
            department = filter.department,
            overdueOnly = filter.overdueOnly,
            today = LocalDate.now(),
            limit = limit,
            offset = offset
        ).map {
            it.toDomain()
        }
    }

    override suspend fun getRequestsPage(limit: Int, offset: Int): List<Request> {
        return dao.getRequestsPage(limit, offset).map { it.toDomain() }
    }

    override suspend fun getRequestById(id: Long): Request? {
        return dao.getRequestById(id)?.toDomain()
    }

    override suspend fun addRequest(request: Request) {
        dao.insertRequest(request.toEntity())
    }

    override suspend fun updateRequest(request: Request) {
        dao.updateRequest(request.toEntity())
    }

    override suspend fun deleteRequest(request: Request) {
        dao.deleteRequest(request.toEntity())
    }
}