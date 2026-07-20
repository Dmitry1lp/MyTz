package com.practicum.mytz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.practicum.mytz.app.navigation.Route
import com.practicum.mytz.core.database.BenchmarkViewModel
import com.practicum.mytz.core.database.test.TestDataViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: TestDataViewModel = koinViewModel(),
    benchmarkViewModel: BenchmarkViewModel = koinViewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Учёт заявок")
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Button(
                modifier = Modifier.fillMaxWidth(),

                onClick = {

                    navController.navigate(Route.Employees.route)
                }
            ) {
                Text("Сотрудники")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),

                onClick = {
                    navController.navigate(Route.Requests.route)
                }
            ) {
                Text("Заявки")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),

                onClick = {
                    navController.navigate(Route.Reports.route)
                }
            ) {
                Text("Отчёты")
            }

            Button(
                onClick = {
                    viewModel.generate()
                }
            ) {
                Text("TEST")
            }

            Button(
                onClick = {
                    viewModel.clear()
                }
            ) {
                Text("CLEAR TEST")
            }

            Button(
                onClick = {
                    benchmarkViewModel.start()
                }
            ) {
                Text("Запустить тест БД")
            }
        }
    }
}