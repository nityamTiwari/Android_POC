package com.ferrytech.android_poc.ui.data

import com.ferrytech.android_poc.ui.model.Employee

data class EmployeeUIState(
    var isLoading : Boolean  = false,
    var employeeList : List<Employee> = emptyList()
)
