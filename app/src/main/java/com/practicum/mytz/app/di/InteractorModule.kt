package com.practicum.mytz.app.di

import com.practicum.mytz.feature_employee.domain.interactor.EmployeeInteractor
import com.practicum.mytz.feature_reports.domain.interactor.ReportInteractor
import com.practicum.mytz.feature_request.domain.interactor.RequestInteractor
import com.practicum.mytz.feature_request.domain.validator.StatusTransitionValidator
import org.koin.dsl.module

val interactorModule = module {

    single {
        EmployeeInteractor(get())
    }

    single {
        RequestInteractor(get(), get())
    }

    single {
        StatusTransitionValidator()
    }

    single {
        ReportInteractor(get())
    }
}