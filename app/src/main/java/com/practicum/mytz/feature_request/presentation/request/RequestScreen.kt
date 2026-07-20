package com.practicum.mytz.feature_request.presentation.request

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.core.request.domain.model.Request
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestScreen(
    state: RequestState,
    onIntent: (RequestIntent) -> Unit,
    onAddClick: () -> Unit,
    onRequestClick: (Request) -> Unit,
    onOpenFilter: () -> Unit
) {

    val listState = rememberLazyListState()

    LaunchedEffect(listState) {

        snapshotFlow {
            listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
        }
            .collectLatest { lastVisible ->

                if (
                    lastVisible != null &&
                    lastVisible >= state.requests.size - 5
                ) {
                    onIntent(
                        RequestIntent.LoadNextPage
                    )
                }
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Заявки")
                },
                actions = {
                    TextButton(
                        onClick = {
                            onOpenFilter()
                        }
                    ) {
                        Text("Фильтр")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick
            ) {
                Text("+")
            }
        }
    ) { padding ->

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(state.requests) { index, request ->

                RequestItem(
                    request = request,
                    onClick = {
                        onRequestClick(request)
                    }
                )
            }
        }
    }
}