package com.practicum.mytz.feature_request.presentation.edit

sealed interface RequestEditIntent {
    data class Load(val requestId: Long) : RequestEditIntent
    data class DescriptionChanged(val value: String) : RequestEditIntent
    data class DeadlineChanged(val value: String) : RequestEditIntent
    data class ExecutorSelected(val employeeId: Long) : RequestEditIntent
    data object SaveClicked : RequestEditIntent
}