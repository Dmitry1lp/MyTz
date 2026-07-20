package com.practicum.mytz.feature_employee.data.repository

import com.practicum.mytz.core.database.dao.EmployeeDao
import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_employee.data.mapper.toDomain
import com.practicum.mytz.feature_employee.data.mapper.toEntity
import com.practicum.mytz.feature_employee.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EmployeeRepositoryImpl(
    private val dao: EmployeeDao
) : EmployeeRepository {

    override fun getEmployees(): Flow<List<Employee>> {
        return dao.getEmployees()
            .map { employees ->
                employees.map { it.toDomain() }
            }
    }

    override suspend fun getEmployeeById(id: Long): Employee? {
        return dao.getEmployeeById(id)?.toDomain()
    }

    override suspend fun addEmployee(employee: Employee) {
        dao.insertEmployee(employee.toEntity())
    }

    override suspend fun updateEmployee(employee: Employee) {
        dao.updateEmployee(employee.toEntity())
    }

    override suspend fun deleteEmployee(employee: Employee) {
        dao.deleteEmployee(employee.toEntity())
    }

    override fun searchEmployees(query: String): Flow<List<Employee>> {
        return dao.searchEmployees(query)
            .map { employees ->
                employees.map { it.toDomain() }
            }
    }
}