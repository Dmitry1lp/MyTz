package com.practicum.mytz.feature_request.data.mapper

import com.practicum.mytz.core.database.entity.RequestEntity
import com.practicum.mytz.core.request.domain.model.Request

fun RequestEntity.toDomain(): Request {
    return Request(
        id = id,
        number = number,
        createdAt = createdAt,
        authorId = authorId,
        executorId = executorId,
        description = description,
        deadline = deadline,
        status = status
    )
}



fun Request.toEntity(): RequestEntity {
    return RequestEntity(
        id = id,
        number = number,
        createdAt = createdAt,
        authorId = authorId,
        executorId = executorId,
        description = description,
        deadline = deadline,
        status = status
    )
}