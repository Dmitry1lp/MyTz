package com.practicum.mytz.feature_employee.data.mapper

import com.practicum.mytz.core.database.entity.EmployeeEntity
import com.practicum.mytz.core.employee.domain.model.Employee

fun EmployeeEntity.toDomain(): Employee {
    return Employee(
        id = id,
        fullName = fullName,
        department = department,
        position = position
    )
}


fun Employee.toEntity(): EmployeeEntity {
    return EmployeeEntity(
        id = id,
        fullName = fullName,
        department = department,
        position = position
    )
}