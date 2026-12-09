package com.ferrytech.android_poc.ui.repository

import android.util.Log
import com.ferrytech.android_poc.ui.model.Attendance
import com.ferrytech.android_poc.ui.model.CalculateWorkingHours
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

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

    override suspend fun getTotalWorkingHours(): CalculateWorkingHours {
        return withContext(Dispatchers.IO){
            Log.d("DispatcherPOC", "On IO Thread")
            delay(2000)
            CalculateWorkingHours(1,"300")
        }
    }
}