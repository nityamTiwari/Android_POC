package com.ferrytech.android_poc.ui.repository

import com.ferrytech.android_poc.ui.model.Attendance

interface AttendanceRepository {

    fun getAttendance(): List<Attendance>

    fun getTodayAttendace(): Attendance
}