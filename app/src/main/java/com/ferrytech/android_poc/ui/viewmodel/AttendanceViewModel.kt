package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrytech.android_poc.ui.data.AttendanceUiState
import com.ferrytech.android_poc.ui.repository.AttendanceRepository
import com.ferrytech.android_poc.ui.repository.FakeAttendanceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AttendanceViewModel : ViewModel() {

    private val repository: AttendanceRepository = FakeAttendanceRepository()
    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState: StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    fun loadAttendance() {
        viewModelScope.launch {

            Log.d("Attendance", "Loading on Main")

            val attendance = repository.getAttendance()
            val todayAttendance = repository.getTodayAttendace()
            val totalWokringHours = repository.getTotalWorkingHours()
            Log.d("Attendance", "Returned to Main")

            _uiState.update { current ->
                current.copy(
                    attendanceList = attendance,
                    todayAttendance = todayAttendance,
                    totalWorkingHours = totalWokringHours
                )
            }
        }

    }
}
