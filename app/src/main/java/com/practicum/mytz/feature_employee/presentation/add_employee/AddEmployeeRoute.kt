package com.practicum.mytz.feature_employee.presentation.add_employee

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddEmployeeRoute(
    onBackClick: () -> Unit,
    viewModel: AddEmployeeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when(effect) {
                AddEmployeeEffect.NavigateBack -> {
                    onBackClick()
                }

                is AddEmployeeEffect.ShowMessage -> {
                    // позже
                }
            }
        }
    }

    AddEmployeeScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onBackClick = onBackClick
    )
}