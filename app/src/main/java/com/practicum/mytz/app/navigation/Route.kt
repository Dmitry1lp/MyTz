package com.practicum.mytz.app.navigation

sealed class Route(val route: String) {
    data object Main : Route("main")
    data object Employees : Route("employees")
    data object Requests : Route("requests")
    data object Reports : Route("reports")
    data object AddEmployee : Route("add_employee")
    data object AddRequest : Route("add_request")
    data object RequestDetails : Route("request/{id}") {
        fun createRoute(id: Long): String {
            return "request/$id"
        }
    }
    data object RequestEdit : Route("request_edit/{id}") {
        fun createRoute(id: Long): String {
            return "request_edit/$id"
        }
    }
}