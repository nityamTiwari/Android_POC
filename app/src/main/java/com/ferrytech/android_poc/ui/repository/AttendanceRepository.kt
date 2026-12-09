package com.ferrytech.android_poc.ui.repository

import com.ferrytech.android_poc.ui.model.Attendance
import com.ferrytech.android_poc.ui.model.CalculateWorkingHours

interface AttendanceRepository {

    fun getAttendance(): List<Attendance>

    fun getTodayAttendace(): Attendance

    suspend fun getTotalWorkingHours(): CalculateWorkingHours
}