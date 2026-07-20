package com.practicum.mytz.feature_request.presentation.details

sealed interface RequestDetailsEffect {
    data object NavigateBack : RequestDetailsEffect
    data class ShowMessage(val message: String) : RequestDetailsEffect
    data class NavigateToEdit(val requestId: Long) : RequestDetailsEffect
}