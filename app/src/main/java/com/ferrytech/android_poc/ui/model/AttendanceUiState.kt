package com.ferrytech.android_poc.ui.model

data class AttendanceUiState(
    val isLoading: Boolean = false,
    val attendanceList: List<Attendance> = emptyList(),
    val todayAttendance: Attendance? = null
)
