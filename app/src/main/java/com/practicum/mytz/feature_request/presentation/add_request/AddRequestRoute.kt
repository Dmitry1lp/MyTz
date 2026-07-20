package com.practicum.mytz.feature_request.presentation.add_request

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddRequestRoute(
    navController: NavController,
    viewModel: AddRequestViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                AddRequestEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is AddRequestEffect.ShowMessage -> {

                }
            }
        }
    }

    AddRequestScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onBackClick = {
            navController.popBackStack()
        }
    )
}