package com.practicum.mytz.feature_employee.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.practicum.mytz.app.navigation.Route
import com.practicum.mytz.core.employee.domain.model.Employee
import com.practicum.mytz.feature_employee.presentation.state.EmployeeIntent
import com.practicum.mytz.feature_employee.presentation.state.EmployeeState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(
    state: EmployeeState,
    onIntent: (EmployeeIntent) -> Unit,
    onAddEmployeeClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Сотрудники")
                }
            )
        },
        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddEmployeeClick
            ) {

                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.employees) { employee ->
                EmployeeItem(employee)
            }
        }
    }
}