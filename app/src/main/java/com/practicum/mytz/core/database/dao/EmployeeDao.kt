package com.practicum.mytz.core.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.practicum.mytz.core.database.entity.EmployeeEntity
import com.practicum.mytz.core.employee.domain.model.Employee
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employees ORDER BY fullName")
    fun getEmployees(): Flow<List<EmployeeEntity>>

    @Query("SELECT * FROM employees WHERE id = :id")
    suspend fun getEmployeeById(id: Long): EmployeeEntity?

    @Insert
    suspend fun insertEmployee(employee: EmployeeEntity): Long

    @Insert
    suspend fun insertEmployees(employees: List<EmployeeEntity>)

    @Update
    suspend fun updateEmployee(employee: EmployeeEntity)

    @Query("DELETE FROM employees")
    suspend fun deleteAllEmployees()

    @Query("SELECT id FROM employees")
    suspend fun getEmployeeIds(): List<Long>

    @Delete
    suspend fun deleteEmployee(employee: EmployeeEntity)

    @Query(""" SELECT *  FROM employees WHERE fullName = :name """)
    suspend fun getEmployeeByName(name: String): EmployeeEntity?

    @Query(""" SELECT * FROM employees WHERE fullName = :name""")
    suspend fun findEmployeeByName(name: String): EmployeeEntity?

    @Query(""" SELECT *  FROM employees WHERE fullName LIKE '%' || :query || '%' ORDER BY fullName""")
    fun searchEmployees(query: String): Flow<List<EmployeeEntity>>
}