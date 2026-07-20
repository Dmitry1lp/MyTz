package com.practicum.mytz.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class EmployeeEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fullName: String,
    val department: String,
    val position: String
)