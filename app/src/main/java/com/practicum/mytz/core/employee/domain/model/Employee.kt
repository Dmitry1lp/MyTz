package com.practicum.mytz.core.employee.domain.model

data class Employee(
    val id: Long = 0,
    val fullName: String,
    val department: String,
    val position: String,
)
