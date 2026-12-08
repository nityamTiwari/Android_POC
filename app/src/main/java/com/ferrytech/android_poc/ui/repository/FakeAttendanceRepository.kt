package com.ferrytech.android_poc.ui.repository

import com.ferrytech.android_poc.ui.model.Attendance

class FakeAttendanceRepository : AttendanceRepository{
    override fun getAttendance(): List<Attendance> {

        return listOf(
            Attendance(1,"07 Dec 2026", "Present"),
            Attendance(2, "06 DEC 2026", "Present"),
            Attendance(3, "05 DEC 2026", "Absent")
        )
    }

    override fun getTodayAttendace(): Attendance {
        return Attendance(1, "9 DEC 2026", "PRESENT")
    }
}