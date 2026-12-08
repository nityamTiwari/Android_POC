package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CoroutineViewModel : ViewModel() {

    private val TAG : String = "CoroutinePOC"
    private var job1 : Job? = null
    private var job2 : Job? = null

    fun startTasks() {
        if (job1?.isActive == true) return

        job1 = viewModelScope.launch {
            try {
                repeat(8) { index ->
                    delay(1000)
                    Log.d(TAG, "coroutine one tick ${index + 1}")
                }
                Log.d(TAG, "coroutine one completed normally")
            } finally {
                Log.d(TAG, "coroutine one cancelled or finished")
            }
        }

        if (job2?.isActive == true) return

        job2 = viewModelScope.launch {
            try {
                repeat(5) { index ->
                    delay(1000)
                    Log.d(TAG, "coroutine two tick ${index + 1}")
                }
                Log.d(TAG, "coroutine two completed normally")
            } finally {
                Log.d(TAG, "coroutine two cancelled or finished")
            }
        }
    }

    fun cancelTask1() {
        job1?.cancel()
    }
}