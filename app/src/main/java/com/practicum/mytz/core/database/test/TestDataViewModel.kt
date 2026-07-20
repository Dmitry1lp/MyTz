package com.practicum.mytz.core.database.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.mytz.core.database.TestDataGenerator
import kotlinx.coroutines.launch

class TestDataViewModel(
    private val generator: TestDataGenerator
) : ViewModel() {

    fun generate() {
        viewModelScope.launch {
            generator.generateAll()
        }
    }

    fun clear() {
        viewModelScope.launch {
            generator.clearDatabase()
        }
    }
}