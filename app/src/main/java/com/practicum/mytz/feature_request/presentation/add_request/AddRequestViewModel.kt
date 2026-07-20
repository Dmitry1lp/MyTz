package com.practicum.mytz.feature_request.presentation.add_request

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.request.domain.model.Request
import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import com.practicum.mytz.feature_request.domain.interactor.RequestInteractor
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class AddRequestViewModel(
    private val requestInteractor: RequestInteractor,
    private val employeeInteractor: EmployeeInteractor
) : ViewModel() {

    private val _state = MutableStateFlow(AddRequestState())
    val state: StateFlow<AddRequestState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<AddRequestEffect>()
    val effect: SharedFlow<AddRequestEffect> = _effect.asSharedFlow()

    init {
        loadEmployees()
    }

    fun handleIntent(
        intent: AddRequestIntent
    ) {
        when (intent) {
            is AddRequestIntent.NumberChanged -> {
                _state.update {
                    it.copy(
                        number = intent.value
                    )
                }
            }

            is AddRequestIntent.DescriptionChanged -> {
                _state.update {
                    it.copy(
                        description = intent.value
                    )
                }
            }

            is AddRequestIntent.AuthorChanged -> {
                _state.update {
                    it.copy(
                        authorId = intent.value
                    )
                }
            }

            is AddRequestIntent.ExecutorChanged -> {
                _state.update {
                    it.copy(
                        executorId = intent.value
                    )
                }
            }

            is AddRequestIntent.DeadlineChanged -> {
                _state.update {
                    it.copy(
                        deadline = intent.value
                    )
                }
            }

            AddRequestIntent.SaveClicked -> {
                saveRequest()
            }
        }
    }

    private fun loadEmployees() {
        viewModelScope.launch {
            employeeInteractor.getEmployees()
                .collect { employees ->
                    _state.update {
                        it.copy(
                            employees = employees
                        )
                    }
                }
        }
    }

    private fun saveRequest() {
        val current = _state.value
        if (current.authorId == null || current.executorId == null) {
            return
        }

        val deadline = try {
            LocalDate.parse(current.deadline)
        } catch (e: Exception) {
            return
        }

        viewModelScope.launch {
            val request = Request(
                number = current.number,
                createdAt = LocalDate.now(),
                authorId = current.authorId,
                executorId = current.executorId,
                description = current.description,
                deadline = deadline,
                status = current.status
            )
            requestInteractor.addRequest(request)
            _effect.emit(AddRequestEffect.NavigateBack)
        }
    }
}