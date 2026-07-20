package com.practicum.mytz.feature_request.presentation.add_request

sealed interface AddRequestEffect {
    data object NavigateBack : AddRequestEffect
    data class ShowMessage(val message: String) : AddRequestEffect
}