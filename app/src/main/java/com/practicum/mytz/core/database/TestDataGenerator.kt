package com.practicum.mytz.core.database

import com.practicum.mytz.core.database.dao.EmployeeDao
import com.practicum.mytz.core.database.dao.RequestDao
import com.practicum.mytz.core.database.entity.EmployeeEntity
import com.practicum.mytz.core.database.entity.RequestEntity
import com.practicum.mytz.core.request.domain.model.RequestStatus
import java.time.LocalDate
import kotlin.random.Random

class TestDataGenerator(
    private val employeeDao: EmployeeDao,
    private val requestDao: RequestDao
) {
    suspend fun generateEmployees(count: Int): List<Long> {
        val ids = mutableListOf<Long>()
        repeat(count) { index ->
            val id = employeeDao.insertEmployee(
                EmployeeEntity(
                    fullName = "Сотрудник ${index + 1}",
                    department = if (index % 2 == 0)
                        "IT"
                    else
                        "QA",
                    position = "Developer"
                )
            )
            ids.add(id)
        }
        return ids
    }

    suspend fun generateRequests(
        employeeIds: List<Long>,
        count: Int
    ) {

        val batch = mutableListOf<RequestEntity>()

        repeat(count) { index ->

            val authorId = employeeIds.random()
            val executorId = employeeIds.random()

            batch.add(
                RequestEntity(
                    number = "REQ-$index",
                    createdAt = LocalDate.now(),
                    authorId = authorId,
                    executorId = executorId,
                    description = "Тестовая заявка $index",

                    deadline =
                        if (index % 5 == 0)
                            LocalDate.now().minusDays((index % 30).toLong())
                        else
                            LocalDate.now().plusDays((index % 30).toLong()),

                    status =
                        if (index < 1000) {
                            RequestStatus.IN_PROGRESS
                        } else {
                            when (index % 3) {
                                0 -> RequestStatus.NEW
                                1 -> RequestStatus.IN_PROGRESS
                                else -> RequestStatus.DONE
                            }
                        }
                )
            )

            if (batch.size == 1000) {
                requestDao.insertRequests(batch)
                batch.clear()
            }
        }

        if (batch.isNotEmpty()) {
            requestDao.insertRequests(batch)
        }
    }

    suspend fun generateAll(
        employeeCount: Int = 1000,
        requestCount: Int = 1_000_000
    ) {
        clearDatabase()
        val employeeIds = generateEmployees(employeeCount)
        generateRequests(
            employeeIds,
            requestCount
        )
    }

    suspend fun clearDatabase() {
        requestDao.deleteAllRequests()
        employeeDao.deleteAllEmployees()
    }
}