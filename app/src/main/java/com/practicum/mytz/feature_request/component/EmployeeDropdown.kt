package com.practicum.mytz.feature_request.component

import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.practicum.mytz.core.employee.domain.model.Employee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDropdown(
    label: String,
    employees: List<Employee>,
    selectedId: Long?,
    onEmployeeSelected: (Employee) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedEmployee = employees.firstOrNull { it.id == selectedId }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedEmployee?.fullName ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            employees.forEach { employee ->
                DropdownMenuItem(
                    text = { Text(employee.fullName) },
                    onClick = {
                        onEmployeeSelected(employee)
                        expanded = false
                    }
                )
            }
        }
    }
}