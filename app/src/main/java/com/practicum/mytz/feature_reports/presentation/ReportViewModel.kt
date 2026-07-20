package com.practicum.mytz.feature_reports.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.feature_reports.domain.interactor.ReportInteractor
import com.practicum.mytz.feature_reports.presentation.state.ReportState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReportViewModel(
    private val interactor: ReportInteractor
) : ViewModel() {
    private val _state = MutableStateFlow(ReportState())
    val state: StateFlow<ReportState> = _state.asStateFlow()

    init {
        loadReport()
    }

    private fun loadReport() {
        viewModelScope.launch {
            interactor.getStatusReport()
                .collect { reports ->
                    _state.value =
                        _state.value.copy(statusReports = reports)
                }
        }
    }
}