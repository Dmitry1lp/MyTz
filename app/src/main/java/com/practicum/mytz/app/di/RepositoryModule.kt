package com.practicum.mytz.app.di

import com.practicum.mytz.feature_employee.data.repository.EmployeeRepositoryImpl
import com.practicum.mytz.feature_employee.domain.repository.EmployeeRepository
import com.practicum.mytz.feature_reports.data.repository.ReportRepositoryImpl
import com.practicum.mytz.feature_reports.domain.repository.ReportRepository
import com.practicum.mytz.feature_request.data.repository.RequestRepositoryImpl
import com.practicum.mytz.feature_request.domain.repository.RequestRepository
import org.koin.dsl.module

val repositoryModule = module {

    single<EmployeeRepository> {
        EmployeeRepositoryImpl(get())
    }

    single<RequestRepository> {
        RequestRepositoryImpl(get())
    }

    single<ReportRepository> {
        ReportRepositoryImpl(get())
    }
}