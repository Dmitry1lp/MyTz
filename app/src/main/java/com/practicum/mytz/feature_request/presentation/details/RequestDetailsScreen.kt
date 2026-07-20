package com.practicum.mytz.feature_request.presentation.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestDetailsScreen(
    state: RequestDetailsState,
    onIntent: (RequestDetailsIntent) -> Unit,
    onBackClick: () -> Unit
) {
    val request = state.request
    val author = state.employees.find { it.id == request?.authorId }
    val executor = state.employees.find { it.id == request?.executorId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Детали заявки")
                },
                navigationIcon = {
                    Button(
                        onClick = onBackClick
                    ) {
                        Text("<")
                    }
                }
            )
        }
    ) { padding ->

        if (state.isLoading) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Text(text = "Загрузка...")
            }
            return@Scaffold
        }

        if (request == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Text(text = "Заявка не найдена")
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            Text(text = "Номер: ${request.number}")
            Text(text = "Описание:")
            Text(text = request.description)
            Text(text = "Создана: ${request.createdAt}")
            Text(text = "Дедлайн: ${request.deadline}")
            Text(text = "Статус: ${request.status}")
            Text(text = "Автор: ${author?.fullName ?: "Неизвестно"}")
            Text(text = "Исполнитель: ${executor?.fullName ?: "Не назначен"}")

            Button(
                onClick = {
                    onIntent(
                        RequestDetailsIntent.DeleteClicked
                    )
                }
            ) {
                Text("Удалить заявку")
            }

            Button(
                onClick = {
                    onIntent(RequestDetailsIntent.ChangeStatusClicked)
                }
            ) {
                Text("Изменить статус")
            }

            Button(
                onClick = {
                    onIntent(RequestDetailsIntent.EditClicked)
                }
            ) {
                Text("Редактировать")
            }
        }
    }
}