package com.practicum.mytz.feature_request.presentation.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.feature_request.component.EmployeeDropdown

@Composable
fun RequestEditScreen(
    state: RequestEditState,
    onIntent: (RequestEditIntent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Редактирование заявки")

        OutlinedTextField(
            value = state.description,
            onValueChange = {
                onIntent(RequestEditIntent.DescriptionChanged(it))
            },
            label = {
                Text("Описание")
            }
        )

        OutlinedTextField(
            value = state.deadline,
            onValueChange = {
                onIntent(RequestEditIntent.DeadlineChanged(it))
            },
            label = { Text("Дедлайн YYYY-MM-DD") }
        )

        Text(text = "Исполнитель")

        EmployeeDropdown(
            label = "Исполнитель",
            employees = state.employees,
            selectedId = state.selectedExecutorId,
            onEmployeeSelected = { employee ->
                onIntent(RequestEditIntent.ExecutorSelected(employee.id))
            }
        )
        Button(
            onClick = {
                onIntent(
                    RequestEditIntent.SaveClicked
                )
            }
        ) {
            Text("Сохранить")
        }
    }
}