package com.practicum.mytz.core.database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.practicum.mytz.core.database.Converters
import com.practicum.mytz.core.database.dao.EmployeeDao
import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.core.database.entity.EmployeeEntity
import com.practicum.mytz.core.database.entity.RequestEntity

@Database(
    entities = [EmployeeEntity::class, RequestEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class TzDatabase : RoomDatabase() {
    abstract fun employeeDao(): EmployeeDao
    abstract fun requestDao(): RequestDao
}