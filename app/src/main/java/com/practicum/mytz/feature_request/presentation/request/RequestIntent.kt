package com.practicum.mytz.feature_request.presentation.request

import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.core.request.domain.model.RequestStatus
import com.practicum.mytz.feature_request.domain.filter.RequestFilter

sealed interface RequestIntent {
    data class DeleteRequest(val request: Request) : RequestIntent
    data class ApplyFilter(val filter: RequestFilter) : RequestIntent
    data class StatusChanged(val status: RequestStatus?) : RequestIntent
    data class ExecutorChanged(val executorId: Long?) : RequestIntent
    data class DepartmentChanged(val department: String?) : RequestIntent
    data class OverdueChanged(val enabled: Boolean) : RequestIntent
    data object OpenFilter : RequestIntent
    data object CloseFilter : RequestIntent
    data object LoadRequests : RequestIntent
    data object LoadNextPage : RequestIntent
}