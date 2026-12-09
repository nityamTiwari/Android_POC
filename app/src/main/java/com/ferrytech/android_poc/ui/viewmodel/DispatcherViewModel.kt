package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrytech.android_poc.ui.data.AttendanceUiState
import com.ferrytech.android_poc.ui.model.Attendance
import com.ferrytech.android_poc.ui.repository.FakeAttendanceRepository
import com.ferrytech.android_poc.ui.repository.FakeEmployeeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.concurrent.thread
import kotlin.math.log

class DispatcherViewModel: ViewModel() {

    private val TAG : String = "DispatcherPOC"
    private val repository = FakeAttendanceRepository()
    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState : StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    fun testDispatcher(){

        viewModelScope.launch {

            Log.d(TAG,
                "Main : ${Thread.currentThread().name}")

            withContext(Dispatchers.IO){
                Log.d(TAG,
                    "IO : ${Thread.currentThread().name}")
                Thread.sleep(3000)
            }

            withContext(Dispatchers.Default){
                Log.d(TAG,
                    "Default : ${Thread.currentThread().name}")
            }

            withContext(Dispatchers.Unconfined){
                Log.d(TAG,
                    "UnConfined : ${Thread.currentThread().name}")
            }
        }
    }

    //withContext switching
    fun testSwitchDispatcher(){

        viewModelScope.launch {
            Log.d(TAG, "Before IO")

            val result = withContext(Dispatchers.IO){
                Log.d(TAG, "Inside IO Before Delay")
                delay(3000)
                Log.d(TAG, "Inside IO After Delay")
                "Attendance Loaded"
            }

            Log.d(TAG, "After IO: $result")
        }
    }

    //withContext Test
    fun getTotalAttendance(){
        viewModelScope.launch {
            Log.d(TAG, "Loading on Main")
            Log.d(TAG, "Inside Coroutine Thread: ${Thread.currentThread().name}")


            val totalWorkingHours = repository.getTotalWorkingHours()

            Log.d(TAG, "Back to Main")

            _uiState.update {
                it.copy(
                    totalWorkingHours =totalWorkingHours
                )
            }
        }
        Log.d(TAG, "OUTSIDE COROUTINE")
    }

}