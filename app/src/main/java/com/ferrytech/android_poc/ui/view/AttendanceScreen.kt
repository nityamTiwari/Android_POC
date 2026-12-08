package com.ferrytech.android_poc.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ferrytech.android_poc.ui.viewmodel.AttendanceViewModel

    @Composable
    fun AttendanceScreen(
        viewModel: AttendanceViewModel = viewModel()
    ) {
        val state by viewModel.uiState.collectAsStateWithLifecycle()

        LaunchedEffect(Unit) {
            viewModel.loadAttendance()
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Today's Attendance")

            state.todayAttendance?.let {
                attendance ->
                Text("Date: ${attendance.date}")
                Text("Status: ${attendance.status}")
            }?: Text("No Attendance data for today")

            // Attendance History
            Text("Attendance History")

            state.attendanceList.forEach { attendance ->
                Text("${attendance.date} - ${attendance.status}")
            }
        }
    }
