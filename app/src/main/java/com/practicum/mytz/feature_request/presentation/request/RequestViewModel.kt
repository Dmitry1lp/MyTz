package com.practicum.mytz.feature_request.presentation.request

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import com.practicum.mytz.feature_request.domain.filter.RequestFilter
import com.practicum.mytz.feature_request.domain.interactor.RequestInteractor
import com.practicum.mytz.feature_request.presentation.filter.FilterState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RequestViewModel(
    private val interactor: RequestInteractor,
    private val employeeInteractor: EmployeeInteractor
) : ViewModel() {
    private val _state = MutableStateFlow(RequestState())
    val state: StateFlow<RequestState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RequestEffect>()
    val effect: SharedFlow<RequestEffect> = _effect.asSharedFlow()

    private val employeeSearchQuery = MutableStateFlow("")

    private val _filterState = MutableStateFlow(FilterState())
    val filterState = _filterState.asStateFlow()

    init {
        handleIntent(RequestIntent.LoadNextPage)
        observeEmployeeSearch()
    }

    fun handleIntent(intent: RequestIntent) {
        when (intent) {

            RequestIntent.LoadRequests ->
                loadNextPage()


            RequestIntent.LoadNextPage ->
                loadNextPage()

            RequestIntent.OpenFilter ->
                openFilter()


            RequestIntent.CloseFilter ->
                closeFilter()

            is RequestIntent.ExecutorChanged -> {
                _filterState.update {
                    it.copy(
                        filter = it.filter.copy(
                            executorId = intent.executorId
                        )
                    )
                }
            }

            is RequestIntent.DepartmentChanged -> {
                _filterState.update {
                    it.copy(
                        filter = it.filter.copy(
                            department = intent.department
                        )
                    )
                }
            }

            is RequestIntent.OverdueChanged -> {
                _filterState.update {
                    it.copy(
                        filter = it.filter.copy(
                            overdueOnly = intent.enabled
                        )
                    )
                }
            }

            is RequestIntent.StatusChanged -> {
                _filterState.update {
                    it.copy(
                        filter = it.filter.copy(
                            status = intent.status
                        )
                    )
                }
            }

            is RequestIntent.ApplyFilter -> {
                applyFilter(intent.filter)
            }

            is RequestIntent.DeleteRequest -> {
                deleteRequest(intent.request)
            }
        }
    }

    private fun loadNextPage() {
        if (state.value.isLoading) return
        if (!state.value.hasNextPage) return

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }

            val page = interactor.getFilteredRequests(
                filter = state.value.filter,
                limit = state.value.pageSize,
                offset = state.value.page * state.value.pageSize
            )

            _state.update {
                it.copy(
                    requests = it.requests + page,
                    page = it.page + 1,
                    isLoading = false,
                    hasNextPage = page.size == it.pageSize
                )
            }
        }
    }

    private fun applyFilter(filter: RequestFilter) {
        _state.update {
            it.copy(
                filter = filter,
                requests = emptyList(),
                page = 0,
                hasNextPage = true
            )
        }
        loadNextPage()
    }

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    private fun observeEmployeeSearch() {
        viewModelScope.launch {
            employeeSearchQuery
                .debounce(300)
                .flatMapLatest { query ->
                    if (query.isBlank()) {
                        employeeInteractor.getEmployees()
                    } else {
                        employeeInteractor.searchEmployees(query)
                    }
                }
                .collect { employees ->
                    _filterState.update {
                        it.copy(
                            employees = employees
                        )
                    }
                }
        }
    }

    private fun openFilter() {
        _filterState.update {
            it.copy(
                isVisible = true
            )
        }
    }

    private fun closeFilter() {
        _filterState.update {
            it.copy(
                isVisible = false
            )
        }
    }

    private fun deleteRequest(request: Request) {
        viewModelScope.launch {
            interactor.deleteRequest(request)
        }
    }
}