package com.practicum.mytz.core.database.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.practicum.mytz.core.database.entity.EmployeeEntity
import com.practicum.mytz.core.database.entity.RequestEntity

data class RequestWithEmployeesEntity(

    @Embedded
    val request: RequestEntity,

    @Relation(
        parentColumn = "authorId",
        entityColumn = "id"
    )
    val author: EmployeeEntity,

    @Relation(
        parentColumn = "executorId",
        entityColumn = "id"
    )
    val executor: EmployeeEntity
)
