package com.ferrytech.android_poc.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.ferrytech.android_poc.ui.model.EmployeeUIState
import com.ferrytech.android_poc.ui.repository.EmployeeRepository
import com.ferrytech.android_poc.ui.repository.FakeEmployeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class EmployeeViewModel : ViewModel() {

    private val repository : EmployeeRepository = FakeEmployeeRepository()
    private val _uiState = MutableStateFlow(EmployeeUIState())
    val uistate : StateFlow<EmployeeUIState> = _uiState.asStateFlow()


    fun loadEmployee(){

        var employee = repository.getEmployee()
        _uiState.update {
            it.copy(
                employeeList = employee
            )
        }
    }

}