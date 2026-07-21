package com.practicum.mytz.feature_request.domain.repository

import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.core.request.domain.model.RequestStatus
import com.practicum.mytz.feature_request.domain.filter.RequestFilter
import kotlinx.coroutines.flow.Flow

interface RequestRepository {

    fun getRequestsByStatus(status: RequestStatus): Flow<List<Request>>

    fun getOverdueRequests(): Flow<List<Request>>

    fun getOverdueExecutorRequests(executorId: Long): Flow<List<Request>>

    fun getRequestsByDepartment(department: String): Flow<List<Request>>

    fun getRequests(): Flow<List<Request>>

    fun getRequestsByExecutor(executorId: Long): Flow<List<Request>>

    fun getExecutorRequestsByStatus(executorId: Long, status: RequestStatus): Flow<List<Request>>

    suspend fun getFilteredRequests(filter: RequestFilter, limit: Int, offset: Int): List<Request>

    suspend fun getRequestById(id: Long): Request?

    suspend fun addRequest(request: Request)

    suspend fun updateRequest(request: Request)

    suspend fun deleteRequest(request: Request)

    suspend fun getRequestsPage(limit: Int, offset: Int): List<Request>
}