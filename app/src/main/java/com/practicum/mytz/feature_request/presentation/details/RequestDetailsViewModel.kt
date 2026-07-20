package com.practicum.mytz.feature_request.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.request.domain.model.RequestStatus
import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import com.practicum.mytz.feature_request.domain.interactor.RequestInteractor
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RequestDetailsViewModel(
    private val interactor: RequestInteractor,
    private val employeeInteractor: EmployeeInteractor
) : ViewModel() {

    private val _state = MutableStateFlow(RequestDetailsState())
    val state: StateFlow<RequestDetailsState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RequestDetailsEffect>()
    val effect: SharedFlow<RequestDetailsEffect> = _effect.asSharedFlow()

    fun handleIntent(intent: RequestDetailsIntent) {
        when (intent) {

            is RequestDetailsIntent.LoadRequest -> {
                loadRequest(intent.id)
            }

            RequestDetailsIntent.DeleteClicked -> {
                deleteRequest()
            }

            RequestDetailsIntent.ChangeStatusClicked -> {
                changeStatus()
            }

            RequestDetailsIntent.EditClicked -> {
                navigateToEdit()
            }

            RequestDetailsIntent.DismissExecutorDialog -> {
                closeExecutorDialog()
            }

            is RequestDetailsIntent.ExecutorSelected -> {
                changeExecutor(intent.employeeId)
            }
        }
    }

    private fun loadRequest(id: Long) {
        viewModelScope.launch {

            val request = interactor.getRequestById(id)
            val employees = employeeInteractor
                .getEmployees()
                .first()

            _state.update {
                it.copy(
                    request = request,
                    employees = employees,
                    isLoading = false
                )
            }
        }
    }

    private fun changeStatus() {
        viewModelScope.launch {

            val request = _state.value.request ?: return@launch

            val newStatus = when (request.status) {
                RequestStatus.NEW -> RequestStatus.IN_PROGRESS
                RequestStatus.IN_PROGRESS -> RequestStatus.DONE
                RequestStatus.DONE -> {
                    _effect.emit(
                        RequestDetailsEffect.ShowMessage(
                            "Заявка уже выполнена"
                        )
                    )
                    return@launch
                }
            }

            val result = interactor.changeStatus(
                request.id,
                newStatus
            )

            if (result.isSuccess) {
                loadRequest(request.id)
            } else {
                _effect.emit(
                    RequestDetailsEffect.ShowMessage(
                        result.exceptionOrNull()?.message ?: "Ошибка"
                    )
                )
            }
        }
    }

    private fun closeExecutorDialog() {
        _state.update {
            it.copy(
                isExecutorDialogVisible = false
            )
        }
    }

    private fun navigateToEdit() {
        viewModelScope.launch {
            val request = _state.value.request ?: return@launch
            _effect.emit(
                RequestDetailsEffect.NavigateToEdit(
                    request.id
                )
            )
        }
    }

    private fun changeExecutor(employeeId: Long) {

        viewModelScope.launch {
            val request = _state.value.request ?: return@launch
            val result = interactor.changeExecutor(request.id, employeeId)

            if (result.isSuccess) {
                closeExecutorDialog()
                loadRequest(request.id)
            } else {
                _effect.emit(
                    RequestDetailsEffect.ShowMessage(
                        result.exceptionOrNull()?.message
                            ?: "Ошибка изменения исполнителя"
                    )
                )
            }
        }
    }

    private fun deleteRequest() {
        viewModelScope.launch {
            val request = _state.value.request ?: return@launch
            interactor.deleteRequest(request)
            _effect.emit(
                RequestDetailsEffect.NavigateBack
            )
        }
    }
}