package com.practicum.mytz.core.database

import com.practicum.mytz.core.database.dao.EmployeeDao
import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.core.request.domain.model.RequestStatus
import java.time.LocalDate

class DatabaseBenchmark(
    private val requestDao: RequestDao,
    private val employeeDao: EmployeeDao
) {
    suspend fun measure(employeeName: String) {
        val employee = employeeDao.findEmployeeByName(employeeName)

        println(
            """
        ======================
        Сотрудник найден:
        $employee
        ======================
        """.trimIndent()
        )

        if (employee == null) {
            return
        }

        val executorId = employee.id
        val all = requestDao.getRequestsByExecutorBenchmark(executorId)

        println(
            """
        ======================
        Реальный ID: $executorId
        Всего заявок: ${all.size}
        В работе:
        ${all.count { it.status == RequestStatus.IN_PROGRESS }}
        Просрочено:
        ${all.count { it.deadline < LocalDate.now() }}
        ======================
        """.trimIndent()
        )

        val start = System.currentTimeMillis()
        val result =
            requestDao.getOverdueExecutorRequestsForBenchmark(
                executorId = executorId,
                status = RequestStatus.IN_PROGRESS,
                today = LocalDate.now()
            )
        val end = System.currentTimeMillis()

        println(
            """
        Benchmark
        Найдено:
        ${result.size}
        Время:
        ${end - start} ms
        """.trimIndent()
        )
    }
}