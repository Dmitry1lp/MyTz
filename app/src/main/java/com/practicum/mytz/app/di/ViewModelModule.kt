package com.practicum.mytz.app.di

import com.practicum.mytz.core.database.BenchmarkViewModel
import com.practicum.mytz.core.database.test.TestDataViewModel
import com.practicum.mytz.feature_employee.presentation.add_employee.AddEmployeeViewModel
import com.practicum.mytz.feature_employee.presentation.vm.EmployeeViewModel
import com.practicum.mytz.feature_reports.presentation.ReportViewModel
import com.practicum.mytz.feature_request.presentation.add_request.AddRequestViewModel
import com.practicum.mytz.feature_request.presentation.details.RequestDetailsViewModel
import com.practicum.mytz.feature_request.presentation.edit.RequestEditViewModel
import com.practicum.mytz.feature_request.presentation.request.RequestViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        EmployeeViewModel(get())
    }

    viewModel {
        AddEmployeeViewModel(get())
    }

    viewModel {
        RequestViewModel(get(),get())
    }

    viewModel {
        AddRequestViewModel(get(), get())
    }

    viewModel {
        RequestDetailsViewModel(get(),get())
    }

    viewModel {
        ReportViewModel(get())
    }

    viewModel {
        RequestEditViewModel(get(), get())
    }

    viewModel {
        TestDataViewModel(get())
    }

    viewModel {
        BenchmarkViewModel(get())
    }
}