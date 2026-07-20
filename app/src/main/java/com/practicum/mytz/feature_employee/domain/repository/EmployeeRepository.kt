package com.practicum.mytz.feature_employee.domain.repository

import com.practicum.mytz.core.employee.domain.model.Employee
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun getEmployees(): Flow<List<Employee>>

    suspend fun getEmployeeById(id: Long): Employee?

    suspend fun addEmployee(employee: Employee)

    suspend fun updateEmployee(employee: Employee)

    suspend fun deleteEmployee(employee: Employee)

    fun searchEmployees(query: String): Flow<List<Employee>>
}