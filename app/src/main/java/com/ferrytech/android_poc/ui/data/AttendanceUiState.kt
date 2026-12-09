package com.ferrytech.android_poc.ui.data

import com.ferrytech.android_poc.ui.model.Attendance
import com.ferrytech.android_poc.ui.model.CalculateWorkingHours

data class AttendanceUiState(
    val isLoading: Boolean = false,
    val attendanceList: List<Attendance> = emptyList(),
    val todayAttendance: Attendance? = null,
    val totalWorkingHours: CalculateWorkingHours? = null
)
