package com.practicum.mytz.app.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.practicum.mytz.MainScreen
import com.practicum.mytz.feature_employee.presentation.EmployeeRoute
import com.practicum.mytz.feature_employee.presentation.add_employee.AddEmployeeRoute
import com.practicum.mytz.feature_reports.presentation.ReportRoute
import com.practicum.mytz.feature_request.presentation.add_request.AddRequestRoute
import com.practicum.mytz.feature_request.presentation.details.RequestDetailsRoute
import com.practicum.mytz.feature_request.presentation.edit.RequestEditRoute
import com.practicum.mytz.feature_request.presentation.request.RequestRoute

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Main.route
    ) {
        composable(Route.Main.route) {
            MainScreen(navController = navController)
        }

        composable(Route.Employees.route) {
            EmployeeRoute(navController = navController)
        }

        composable(Route.Requests.route) {
            RequestRoute(navController = navController)
        }

        composable(Route.Reports.route) {
            ReportRoute(navController = navController)
        }

        composable(Route.AddEmployee.route) {
            AddEmployeeRoute(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Route.AddRequest.route) {
            AddRequestRoute(navController = navController)
        }

        composable(route = Route.RequestDetails.route) { backStackEntry ->

            val requestId =
                backStackEntry.arguments
                    ?.getString("id")
                    ?.toLong()
                    ?: return@composable

            RequestDetailsRoute(
                requestId = requestId,
                navController = navController
            )
        }

        composable(route = Route.RequestEdit.route) { backStackEntry ->
            val requestId = backStackEntry.arguments
                    ?.getString("id")
                    ?.toLong()
                    ?: return@composable

            RequestEditRoute(
                requestId = requestId,
                navController = navController
            )
        }
    }
}