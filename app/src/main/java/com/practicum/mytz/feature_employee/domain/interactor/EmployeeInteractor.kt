package com.practicum.mytz.feature_employee.domain.interactor

import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_employee.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow

class EmployeeInteractor(private val repository: EmployeeRepository) {
    fun getEmployees(): Flow<List<Employee>> {
        return repository.getEmployees()
    }

    suspend fun addEmployee(employee: Employee) {
        repository.addEmployee(employee)
    }

    fun searchEmployees(query: String): Flow<List<Employee>> {
        return repository.searchEmployees(query)
    }

    suspend fun deleteEmployee(employee: Employee) {
        repository.deleteEmployee(employee)
    }
}