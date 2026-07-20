package com.practicum.mytz.feature_employee.presentation.add_employee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEmployeeScreen(
    state: AddEmployeeState,
    onIntent: (AddEmployeeIntent) -> Unit,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Добавить сотрудника")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Text("←")
                    }
                }
            )
        }

    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = state.fullName,
                onValueChange = {
                    onIntent(AddEmployeeIntent.FullNameChanged(it))
                },
                label = { Text("ФИО") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.department,
                onValueChange = {
                    onIntent(AddEmployeeIntent.DepartmentChanged(it))
                },
                label = { Text("Подразделение") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.position,
                onValueChange = {
                    onIntent(AddEmployeeIntent.PositionChanged(it))
                },
                label = { Text("Должность") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    onIntent(AddEmployeeIntent.SaveClicked)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Сохранить")
            }
        }
    }
}