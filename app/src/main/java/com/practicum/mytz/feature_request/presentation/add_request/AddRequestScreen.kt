package com.practicum.mytz.feature_request.presentation.add_request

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
import com.practicum.mytz.feature_request.component.EmployeeDropdown

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRequestScreen(
    state: AddRequestState,
    onIntent: (AddRequestIntent) -> Unit,
    onBackClick: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Новая заявка")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Text("<")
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
                value = state.number,
                onValueChange = {
                    onIntent(AddRequestIntent.NumberChanged(it))
                },
                label = {
                    Text("Номер заявки")
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.description,
                onValueChange = {
                    onIntent(AddRequestIntent.DescriptionChanged(it))
                },
                label = {
                    Text("Описание")
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.deadline,
                onValueChange = {
                    onIntent(AddRequestIntent.DeadlineChanged(it))
                },
                label = {
                    Text("Дедлайн (2026-07-18)")
                },
                modifier = Modifier.fillMaxWidth()
            )

            EmployeeDropdown(
                label = "Автор",
                employees = state.employees,
                selectedId = state.authorId,
                onEmployeeSelected = {
                    onIntent(
                        AddRequestIntent.AuthorChanged(it.id)
                    )
                }
            )

            EmployeeDropdown(
                label = "Исполнитель",
                employees = state.employees,
                selectedId = state.executorId,
                onEmployeeSelected = {
                    onIntent(
                        AddRequestIntent.ExecutorChanged(it.id)
                    )
                }
            )

            Button(
                onClick = {
                    onIntent(AddRequestIntent.SaveClicked)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Сохранить")
            }
        }
    }
}