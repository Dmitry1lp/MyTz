package com.practicum.mytz.feature_reports.domain.interactor

import com.practicum.mytz.feature_reports.domain.repository.ReportRepository

class ReportInteractor(
    private val repository: ReportRepository
) {
    fun getStatusReport() = repository.getStatusReport()

}