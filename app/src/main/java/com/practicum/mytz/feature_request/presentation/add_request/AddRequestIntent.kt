package com.practicum.mytz.feature_request.presentation.add_request

sealed interface AddRequestIntent {
    data class NumberChanged(val value: String) : AddRequestIntent

    data class DescriptionChanged(val value: String) : AddRequestIntent

    data class AuthorChanged(val value: Long) : AddRequestIntent

    data class ExecutorChanged(val value: Long) : AddRequestIntent

    data class DeadlineChanged(val value: String) : AddRequestIntent

    data object SaveClicked : AddRequestIntent
}