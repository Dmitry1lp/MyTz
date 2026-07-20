package com.practicum.mytz.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.practicum.mytz.core.request.domain.model.RequestStatus
import java.time.LocalDate

@Entity(
    tableName = "requests",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["authorId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["executorId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("authorId"),
        Index("executorId"),
        Index("status"),
        Index("deadline"),
        Index(value = ["executorId", "status", "deadline"])
    ]
)
data class RequestEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val number: String,
    val createdAt: LocalDate,
    val authorId: Long,
    val executorId: Long,
    val description: String,
    val deadline: LocalDate,
    val status: RequestStatus
)