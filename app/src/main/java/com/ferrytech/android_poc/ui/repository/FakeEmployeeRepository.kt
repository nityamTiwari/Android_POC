package com.ferrytech.android_poc.ui.repository

import com.ferrytech.android_poc.ui.model.Employee

class FakeEmployeeRepository : EmployeeRepository {

    override fun getEmployee(): List<Employee> {
        return listOf(
            Employee(1,"Govind", "DEV"),
            Employee(2,"Ayush", "DEV"),
            Employee(3,"Nityam", "DEV"),
            Employee(4,"Kriti", "HR"),
            Employee(5,"UV", "BA"),

            )
    }

}