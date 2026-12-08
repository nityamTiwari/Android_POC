package com.ferrytech.android_poc.ui.model

data class EmployeeUIState(
    var isLoading : Boolean  = false,
    var employeeList : List<Employee> = emptyList()
)
