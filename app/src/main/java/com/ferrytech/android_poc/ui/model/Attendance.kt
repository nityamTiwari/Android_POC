package com.ferrytech.android_poc.ui.model

data class Attendance(
    var id: Int,
    var date: String,
    val status: String
)

data class CalculateWorkingHours(
    val employeeId: Int,
    val workingMinutes: String
)