package com.practicum.mytz.feature_employee.presentation.add_employee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddEmployeeViewModel(
    private val interactor: EmployeeInteractor
) : ViewModel() {
    private val _state = MutableStateFlow(AddEmployeeState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<AddEmployeeEffect>()
    val effect: SharedFlow<AddEmployeeEffect> = _effect.asSharedFlow()

    fun handleIntent(
        intent: AddEmployeeIntent
    ) {
        when (intent) {
            is AddEmployeeIntent.FullNameChanged -> {
                _state.update {
                    it.copy(
                        fullName = intent.value
                    )
                }
            }

            is AddEmployeeIntent.DepartmentChanged -> {
                _state.update {
                    it.copy(
                        department = intent.value
                    )
                }
            }

            is AddEmployeeIntent.PositionChanged -> {
                _state.update {
                    it.copy(
                        position = intent.value
                    )
                }
            }

            AddEmployeeIntent.SaveClicked -> {
                saveEmployee()
            }
        }
    }

    private fun saveEmployee() {

        val currentState = _state.value

        if (
            currentState.fullName.isBlank() ||
            currentState.department.isBlank() ||
            currentState.position.isBlank()
        ) {
            viewModelScope.launch {
                _effect.emit(
                    AddEmployeeEffect.ShowMessage(
                        "Заполните все поля"
                    )
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }

            interactor.addEmployee(
                Employee(
                    fullName = currentState.fullName,
                    department = currentState.department,
                    position = currentState.position
                )
            )

            _effect.emit(
                AddEmployeeEffect.NavigateBack
            )
        }
    }
}