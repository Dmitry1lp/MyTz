package com.practicum.mytz.feature_request.presentation.request

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.practicum.mytz.app.navigation.Route
import com.practicum.mytz.feature_request.presentation.filter.FilterBottomSheet
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RequestRoute(
    navController: NavController,
    viewModel: RequestViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val filterState by viewModel.filterState.collectAsStateWithLifecycle()

    FilterBottomSheet(
        state = filterState,
        onDismiss = {
            viewModel.handleIntent(
                RequestIntent.CloseFilter
            )
        },

        onApply = {
            viewModel.handleIntent(
                RequestIntent.ApplyFilter(
                    filterState.filter
                )
            )
            viewModel.handleIntent(
                RequestIntent.CloseFilter
            )
        },

        onStatusChanged = {
            viewModel.handleIntent(
                RequestIntent.StatusChanged(it)
            )
        },

        onExecutorChanged = {
            viewModel.handleIntent(
                RequestIntent.ExecutorChanged(it)
            )
        },

        onDepartmentChanged = {
            viewModel.handleIntent(
                RequestIntent.DepartmentChanged(it)
            )
        },

        onOverdueChanged = {
            viewModel.handleIntent(
                RequestIntent.OverdueChanged(it)
            )
        },
    )

    RequestScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onAddClick = {
            navController.navigate(Route.AddRequest.route)
        },
        onRequestClick = { request ->
            navController.navigate(
                Route.RequestDetails.createRoute(request.id)
            )
        },
        onOpenFilter = {
            viewModel.handleIntent(
                RequestIntent.OpenFilter
            )
        }
    )
}