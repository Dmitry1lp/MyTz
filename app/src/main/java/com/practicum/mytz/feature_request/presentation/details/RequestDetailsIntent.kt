package com.practicum.mytz.feature_request.presentation.details

sealed interface RequestDetailsIntent {
    data class LoadRequest(val id: Long) : RequestDetailsIntent
    data object DeleteClicked : RequestDetailsIntent
    data object ChangeStatusClicked : RequestDetailsIntent
    data object EditClicked : RequestDetailsIntent
    data object DismissExecutorDialog : RequestDetailsIntent
    data class ExecutorSelected(val employeeId: Long) : RequestDetailsIntent
}