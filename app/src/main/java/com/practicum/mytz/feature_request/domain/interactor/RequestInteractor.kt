package com.practicum.mytz.feature_request.domain.interactor

import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.core.request.domain.model.RequestStatus
import com.practicum.mytz.feature_request.domain.filter.RequestFilter
import com.practicum.mytz.feature_request.domain.repository.RequestRepository
import com.practicum.mytz.feature_request.domain.validator.StatusTransitionValidator
import kotlinx.coroutines.flow.Flow

class RequestInteractor(
    private val repository: RequestRepository,
    private val validator: StatusTransitionValidator
) {
    suspend fun changeStatus(requestId: Long, newStatus: RequestStatus): Result<Unit> {

        val request = repository.getRequestById(requestId)
            ?: return Result.failure(
                IllegalArgumentException("Заявка не найдена")
            )

        if (!validator.canChangeStatus(request.status, newStatus)) {
            return Result.failure(
                IllegalStateException("Недопустимый переход статуса")
            )
        }

        repository.updateRequest(
            request.copy(status = newStatus)
        )

        return Result.success(Unit)
    }

    suspend fun changeExecutor(requestId: Long, executorId: Long): Result<Unit> {

        val request = repository.getRequestById(requestId)
            ?: return Result.failure(
                IllegalArgumentException("Заявка не найдена")
            )

        repository.updateRequest(
            request.copy(executorId = executorId)
        )

        return Result.success(Unit)
    }

    suspend fun getRequestById(id: Long): Request? {
        return repository.getRequestById(id)
    }

    suspend fun addRequest(request: Request) {
        repository.addRequest(request)
    }

    suspend fun updateRequest(request: Request) {
        repository.updateRequest(request)
    }

    suspend fun deleteRequest(request: Request) {
        repository.deleteRequest(request)
    }

    suspend fun getFilteredRequests(filter: RequestFilter, limit: Int, offset: Int): List<Request> {
        return repository.getFilteredRequests(
            filter = filter,
            limit = limit,
            offset = offset
        )
    }
}