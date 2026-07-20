package com.practicum.mytz.feature_request.presentation.edit

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RequestEditRoute(
    requestId: Long,
    navController: NavController,
    viewModel: RequestEditViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(requestId) {
        viewModel.handleIntent(
            RequestEditIntent.Load(requestId)
        )
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                RequestEditEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is RequestEditEffect.ShowMessage -> {
                    // позже
                }
            }
        }
    }

    RequestEditScreen(
        state = state,
        onIntent = viewModel::handleIntent
    )
}