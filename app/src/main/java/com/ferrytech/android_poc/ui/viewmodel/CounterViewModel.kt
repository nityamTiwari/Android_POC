package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    private val TAG = "MY_VIEWMODEL"
    var count by mutableIntStateOf(0)
        private set

    fun increment(){
        count++
    }
    fun decrement(){
        if(count > 0){
            count--
        }
    }

    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "onCleared: ")
    }

}