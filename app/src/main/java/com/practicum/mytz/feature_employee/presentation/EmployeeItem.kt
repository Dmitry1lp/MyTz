package com.practicum.mytz.feature_employee.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.core.employee.domain.model.Employee

@Composable
fun EmployeeItem(
    employee: Employee
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {
        Box(
            modifier = Modifier.padding(16.dp)
        ) {
            Column {
                Text(employee.fullName)
                Text(employee.department)
                Text(employee.position)
            }
        }
    }
}