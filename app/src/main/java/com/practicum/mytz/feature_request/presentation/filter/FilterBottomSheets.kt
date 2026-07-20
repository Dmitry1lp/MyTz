package com.practicum.mytz.feature_request.presentation.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.core.request.domain.model.RequestStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    state: FilterState,
    onDismiss: () -> Unit,
    onApply: () -> Unit,
    onStatusChanged: (RequestStatus?) -> Unit,
    onExecutorChanged: (Long?) -> Unit,
    onDepartmentChanged: (String?) -> Unit,
    onOverdueChanged: (Boolean) -> Unit,
) {

    if (!state.isVisible) return

    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Фильтр заявок")

            FilterDropdown(
                title = "Статус",
                selectedText = state.filter.status?.name ?: "Все",
                items = listOf(null) + RequestStatus.entries,
                itemText = { it?.name ?: "Все" },
                onSelected = { onStatusChanged(it) }
            )

            FilterDropdown(
                title = "Исполнитель",
                selectedText = state.employees
                    .find { it.id == state.filter.executorId }?.fullName ?: "Все",
                items = listOf(null) + state.employees,
                itemText = { it?.fullName ?: "Все" },
                onSelected = {
                    onExecutorChanged(it?.id)
                }
            )

            FilterDropdown(
                title = "Подразделение",
                selectedText = state.filter.department ?: "Все",
                items = listOf(null) + state.departments,
                itemText = { it ?: "Все" },
                onSelected = { onDepartmentChanged(it) }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Только просроченные")
                Switch(
                    checked = state.filter.overdueOnly,
                    onCheckedChange = { onOverdueChanged(it) }
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onApply
            ) {
                Text("Применить")
            }

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onDismiss
            ) {
                Text("Отмена")
            }
        }
    }
}