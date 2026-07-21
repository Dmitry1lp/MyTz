package com.practicum.mytz.feature_reports.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.feature_reports.presentation.state.ReportState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    state: ReportState
) {

    val pagerState = rememberPagerState(
        pageCount = { 3 }
    )

    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("Отчёты") }
                )

                TabRow(
                    selectedTabIndex = pagerState.currentPage
                ) {

                    listOf(
                        "По статусам",
                        "Просроченные",
                        "По исполнителям"
                    ).forEachIndexed { index, title ->

                        Tab(
                            selected = pagerState.currentPage == index,

                            onClick = {
                                scope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            },

                            text = { Text(title) }
                        )
                    }
                }
            }
        }
    ) { padding ->

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) { page ->

            when(page) {
                0 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Text(text = "Количество заявок по статусам")

                        state.statusReports.forEach { report ->

                            Card {

                                Column(modifier = Modifier.padding(16.dp)) {

                                    Text(text = report.status.name)

                                    Text(text = "Количество: ${report.count}")
                                }
                            }
                        }
                    }
                }

                1 -> {
                    Column(

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Text(text = "Просроченные заявки")

                        Card {

                            Text(
                                text = "Количество: ${state.overdueRequestsCount}",
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
                2 -> {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Text(text = "Выполненные заявки по исполнителям")

                        state.completedByEmployees.forEach { report ->

                            Card {

                                Column(
                                    modifier = Modifier.padding(16.dp)) {

                                    Text(text = report.fullName)

                                    Text(text = "Выполнено: ${report.count}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}