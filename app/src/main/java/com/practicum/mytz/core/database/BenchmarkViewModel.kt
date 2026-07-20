package com.practicum.mytz.core.database

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class BenchmarkViewModel(
    private val benchmark: DatabaseBenchmark
) : ViewModel() {
    fun start() {
        viewModelScope.launch {
            benchmark.measure(
                "Сотрудник 26"
            )
        }
    }
}