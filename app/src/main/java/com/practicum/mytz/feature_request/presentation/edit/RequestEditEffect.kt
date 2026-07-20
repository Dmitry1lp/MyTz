package com.practicum.mytz.feature_request.presentation.edit

sealed interface RequestEditEffect {
    data object NavigateBack : RequestEditEffect
    data class ShowMessage(val message: String) : RequestEditEffect
}