package com.practicum.mytz.feature_request.presentation.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

class RequestEditViewModel(
    private val interactor: RequestInteractor,
    private val employeeInteractor: EmployeeInteractor
) : ViewModel() {
    private val _state = MutableStateFlow(RequestEditState())
    val state: StateFlow<RequestEditState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RequestEditEffect>()
    val effect: SharedFlow<RequestEditEffect> = _effect.asSharedFlow()

    fun handleIntent(
        intent: RequestEditIntent
    ) {
        when (intent) {
            is RequestEditIntent.Load -> {
                load(intent.requestId)
            }

            is RequestEditIntent.DescriptionChanged -> {
                _state.update {
                    it.copy(
                        description = intent.value
                    )
                }
            }

            is RequestEditIntent.DeadlineChanged -> {
                _state.update {
                    it.copy(
                        deadline = intent.value
                    )
                }
            }

            is RequestEditIntent.ExecutorSelected -> {
                _state.update {
                    it.copy(
                        selectedExecutorId = intent.employeeId
                    )
                }
            }

            RequestEditIntent.SaveClicked -> {
                save()
            }
        }
    }


    private fun load(id: Long) {
        viewModelScope.launch {
            val request = interactor.getRequestById(id)
            val employees = employeeInteractor
                .getEmployees()
                .first()

            request ?: return@launch

            _state.update {
                it.copy(
                    request = request,
                    description = request.description,
                    deadline = request.deadline.toString(),
                    selectedExecutorId = request.executorId,
                    employees = employees,
                    isLoading = false
                )
            }
        }
    }

    private fun save() {
        viewModelScope.launch {
            val currentState = _state.value
            val request = currentState.request ?: return@launch
            val deadline = try {
                java.time.LocalDate.parse(
                    currentState.deadline
                )
            } catch (e: Exception) {
                _effect.emit(
                    RequestEditEffect.ShowMessage(
                        "Некорректная дата"
                    )
                )
                return@launch
            }

            val updatedRequest = request.copy(
                description = currentState.description,
                deadline = deadline,
                executorId = currentState.selectedExecutorId ?: request.executorId
            )
            interactor.updateRequest(updatedRequest)

            _effect.emit(
                RequestEditEffect.NavigateBack
            )
        }
    }
}