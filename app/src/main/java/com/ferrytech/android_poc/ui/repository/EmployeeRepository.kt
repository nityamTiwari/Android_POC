package com.ferrytech.android_poc.ui.repository

import com.ferrytech.android_poc.ui.model.Employee

interface EmployeeRepository {

    fun getEmployee() : List<Employee>
}