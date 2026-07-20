package com.practicum.mytz.feature_employee.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.practicum.mytz.app.navigation.Route
import com.practicum.mytz.feature_employee.presentation.state.EmployeeEffect
import com.practicum.mytz.feature_employee.presentation.vm.EmployeeViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EmployeeRoute(
    navController: NavController,
    viewModel: EmployeeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when(effect) {
                EmployeeEffect.NavigateBack -> {
                    navController.popBackStack()
                }
                is EmployeeEffect.ShowMessage -> {
                    // позже
                }
            }
        }
    }

    EmployeeScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onAddEmployeeClick = {
            navController.navigate(Route.AddEmployee.route)
        }
    )
}