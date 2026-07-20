package com.practicum.mytz.core.database

import androidx.room.TypeConverter
import com.practicum.mytz.core.request.domain.model.RequestStatus
import java.time.LocalDate

class Converters {

    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? =
        date?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? =
        value?.let(LocalDate::parse)

    @TypeConverter
    fun fromStatus(status: RequestStatus): String =
        status.name

    @TypeConverter
    fun toStatus(value: String): RequestStatus =
        RequestStatus.valueOf(value)
}