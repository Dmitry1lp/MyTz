package com.practicum.mytz.feature_request.presentation.details

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.practicum.mytz.app.navigation.Route
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RequestDetailsRoute(
    requestId: Long,
    navController: NavController,
    viewModel: RequestDetailsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(requestId) {
        viewModel.handleIntent(
            RequestDetailsIntent.LoadRequest(requestId)
        )
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                RequestDetailsEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is RequestDetailsEffect.ShowMessage -> {
                    // позже
                }

                is RequestDetailsEffect.NavigateToEdit -> {
                    navController.navigate(
                        Route.RequestEdit.createRoute(
                            effect.requestId
                        )
                    )
                }
            }
        }
    }

    RequestDetailsScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onBackClick = {
            navController.popBackStack()
        }
    )
}