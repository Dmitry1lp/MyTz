package com.practicum.mytz.core.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.practicum.mytz.core.database.entity.EmployeeCompletedReportEntity
import com.practicum.mytz.core.database.entity.RequestEntity
import com.practicum.mytz.core.database.entity.StatusReportEntity
import com.practicum.mytz.core.request.domain.model.RequestStatus
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface RequestDao {
    @Query(""" SELECT * FROM requests WHERE status = :status ORDER BY deadline""")
    fun getRequestsByStatus(status: RequestStatus): Flow<List<RequestEntity>>

    @Query(""" SELECT * FROM requests WHERE deadline < :today AND status != :doneStatus ORDER BY deadline""")
    fun getOverdueRequests(today: LocalDate, doneStatus: RequestStatus = RequestStatus.DONE): Flow<List<RequestEntity>>

    @Query(""" SELECT * FROM requests WHERE executorId = :executorId AND status = :status AND deadline < :today ORDER BY deadline""")
    fun getOverdueExecutorRequests(executorId: Long, status: RequestStatus, today: LocalDate): Flow<List<RequestEntity>>

    @Query(""" SELECT requests.* FROM requests INNER JOIN employees ON requests.executorId = employees.id WHERE employees.department = :department ORDER BY requests.deadline """)
    fun getRequestsByDepartment(department: String): Flow<List<RequestEntity>>

    @Query(""" SELECT status, COUNT(*) AS count FROM requests GROUP BY status """)
    fun getStatusReport(): Flow<List<StatusReportEntity>>

    @Query(""" SELECT * FROM requests ORDER BY deadline """)
    fun getRequests(): Flow<List<RequestEntity>>

    @Query(""" SELECT * FROM requests WHERE executorId = :executorId """)
    fun getRequestsByExecutor(executorId: Long): Flow<List<RequestEntity>>

    @Query(""" SELECT * FROM requests WHERE executorId = :executorId AND status = :status ORDER BY deadline """)
    fun getExecutorRequestsByStatus(executorId: Long, status: RequestStatus): Flow<List<RequestEntity>>

    @Query(""" SELECT * FROM requests WHERE id = :id """)
    suspend fun getRequestById(id: Long): RequestEntity?

    @Query("""SELECT * FROM requests ORDER BY id LIMIT :limit OFFSET :offset """)
    suspend fun getRequestsPage(limit: Int, offset: Int): List<RequestEntity>

    @Insert
    suspend fun insertRequest(request: RequestEntity): Long

    @Insert
    suspend fun insertRequests(requests: List<RequestEntity>)

    @Query("DELETE FROM requests")
    suspend fun deleteAllRequests()

    @Update
    suspend fun updateRequest(request: RequestEntity)

    @Delete
    suspend fun deleteRequest(request: RequestEntity)

    @Query("""
    SELECT *
    FROM requests
    WHERE executorId = :executorId
    AND status = :status
    AND deadline < :today
    ORDER BY deadline
""")
    suspend fun getOverdueExecutorRequestsForBenchmark(
        executorId: Long,
        status: RequestStatus,
        today: LocalDate
    ): List<RequestEntity>

    @Query("SELECT COUNT(*) FROM requests")
    suspend fun getRequestCount(): Int

    @Query(""" SELECT COUNT(*) FROM requests WHERE executorId = :executorId""")
    suspend fun getCountByExecutor(executorId: Long): Int

    @Query(""" SELECT COUNT(*) FROM requests WHERE status = :status""")
    suspend fun getCountByStatus(status: RequestStatus): Int

    @Query(""" SELECT COUNT(*) FROM requests WHERE executorId = :executorId""")
    suspend fun countRequestsByExecutor(executorId: Long): Int

    @Query(""" SELECT COUNT(*) FROM requests WHERE executorId = :executorId AND status = :status""")
    suspend fun countRequestsByExecutorAndStatus(executorId: Long, status: RequestStatus): Int

    @Query(""" SELECT COUNT(*) FROM requests WHERE executorId = :executorId AND status = :status AND deadline < :today""")
    suspend fun countOverdue(executorId: Long, status: RequestStatus, today: LocalDate): Int

    @Query(""" SELECT * FROM requests WHERE executorId = :executorId""")
    suspend fun getRequestsByExecutorBenchmark(executorId: Long): List<RequestEntity>

    @Query(""" SELECT COUNT(*) FROM requests WHERE deadline < :today AND status != :doneStatus """)
    suspend fun getOverdueRequestsCount(today: LocalDate, doneStatus: RequestStatus = RequestStatus.DONE): Int

    @Query("""
        SELECT requests.*
        FROM requests
        INNER JOIN employees
        ON requests.executorId = employees.id
        WHERE
        (:status IS NULL OR requests.status = :status)
        AND
        (:executorId IS NULL OR requests.executorId = :executorId)
        AND
        (:department IS NULL OR employees.department = :department)
        AND
        (
            :overdueOnly = 0
            OR
            (
                requests.deadline < :today
                AND requests.status != :doneStatus
            )
        )
        ORDER BY requests.deadline
        LIMIT :limit
        OFFSET :offset
        """)
    suspend fun getFilteredRequests(
        status: RequestStatus?,
        executorId: Long?,
        department: String?,
        overdueOnly: Boolean,
        today: LocalDate,
        doneStatus: RequestStatus = RequestStatus.DONE,
        limit: Int,
        offset: Int
    ): List<RequestEntity>

    @Query("""
        SELECT
        employees.fullName AS fullName,
        COUNT(requests.id) AS count
        FROM requests
        INNER JOIN employees
        ON employees.id = requests.executorId
        WHERE requests.status = :status
        GROUP BY employees.fullName
        ORDER BY count DESC
        """)
    fun getCompletedRequestsByEmployees(status: RequestStatus = RequestStatus.DONE): Flow<List<EmployeeCompletedReportEntity>>
}