package com.practicum.mytz.feature_request.presentation.request

import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.feature_request.domain.filter.RequestFilter

data class RequestState(
    val requests: List<Request> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val page: Int = 0,
    val pageSize: Int = 50,
    val hasNextPage: Boolean = true,
    val filter: RequestFilter = RequestFilter()
)
