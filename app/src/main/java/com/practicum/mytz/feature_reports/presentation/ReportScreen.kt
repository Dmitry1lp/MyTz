package com.practicum.mytz.feature_reports.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practicum.mytz.feature_reports.presentation.state.ReportState

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    state: ReportState
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Отчёты") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            Text(
                text = "Количество заявок по статусам",
                style = MaterialTheme.typography.titleMedium
            )

            state.statusReports.forEach { report ->

                Card {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                    ) {
                        Text(text = report.status.name)
                        Text(text = "Количество: ${report.count}")
                    }
                }
            }
        }
    }
}