package com.practicum.mytz.core.request.domain.model

import java.time.LocalDate

data class Request(
    val id: Long = 0,
    val number: String,
    val createdAt: LocalDate,
    val authorId: Long,
    val executorId: Long,
    val description: String,
    val deadline: LocalDate,
    val status: RequestStatus
)
