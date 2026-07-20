package com.practicum.mytz.feature_employee.presentation.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import com.practicum.mytz.feature_employee.presentation.state.EmployeeEffect
import com.practicum.mytz.feature_employee.presentation.state.EmployeeIntent
import com.practicum.mytz.feature_employee.presentation.state.EmployeeState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EmployeeViewModel(
    private val interactor: EmployeeInteractor
) : ViewModel() {
    private val _state = MutableStateFlow(EmployeeState())
    val state: StateFlow<EmployeeState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<EmployeeEffect>()
    val effect: SharedFlow<EmployeeEffect> = _effect.asSharedFlow()

    init {
        handleIntent(EmployeeIntent.LoadEmployees)
    }

    fun handleIntent(intent: EmployeeIntent) {

        when (intent) {

            EmployeeIntent.LoadEmployees -> {
                loadEmployees()
            }

            is EmployeeIntent.SearchChanged -> {
                _state.value = _state.value.copy(
                    searchQuery = intent.query
                )
            }

            is EmployeeIntent.SaveEmployee -> {
                saveEmployee(intent.employee)
            }

            is EmployeeIntent.DeleteEmployee -> {
                deleteEmployee(intent.employee)
            }
        }
    }

    private fun loadEmployees() {

        viewModelScope.launch {
            _state.value = _state.value.copy(
                isLoading = true
            )
            interactor.getEmployees()
                .collect { employees ->
                    _state.value = _state.value.copy(
                        employees = employees,
                        isLoading = false
                    )
                }
        }
    }

    private fun deleteEmployee(
        employee: Employee
    ) {
        viewModelScope.launch {
            interactor.deleteEmployee(employee)
            _effect.emit(
                EmployeeEffect.ShowMessage(
                    "Сотрудник удалён"
                )
            )
        }
    }

    private fun saveEmployee(
        employee: Employee
    ) {
        viewModelScope.launch {
            interactor.addEmployee(employee)
            _effect.emit(
                EmployeeEffect.ShowMessage(
                    "Сотрудник добавлен"
                )
            )
        }
    }
}