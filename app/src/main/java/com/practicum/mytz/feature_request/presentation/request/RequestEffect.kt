package com.practicum.mytz.feature_request.presentation.request

sealed interface RequestEffect {
    data class ShowMessage(val message: String) : RequestEffect

    data object NavigateBack : RequestEffect
}