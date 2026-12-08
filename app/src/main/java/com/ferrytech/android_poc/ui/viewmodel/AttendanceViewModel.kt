package com.ferrytech.android_poc.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.ferrytech.android_poc.ui.model.AttendanceUiState
import com.ferrytech.android_poc.ui.repository.AttendanceRepository
import com.ferrytech.android_poc.ui.repository.FakeAttendanceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AttendanceViewModel : ViewModel() {

    private val repository: AttendanceRepository = FakeAttendanceRepository()
    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState: StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    fun loadAttendance() {
        val attendance = repository.getAttendance()
        val todayAttendance = repository.getTodayAttendace()

        _uiState.update { current ->
            current.copy(
                attendanceList = attendance,
                todayAttendance = todayAttendance
            )
        }
    }
}
