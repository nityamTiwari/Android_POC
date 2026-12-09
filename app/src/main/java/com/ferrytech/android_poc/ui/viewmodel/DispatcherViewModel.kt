package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DispatcherViewModel: ViewModel() {

    private var TAG : String = "DispatcherPOC"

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
                    "Main : ${Thread.currentThread().name}")
            }
        }
    }
}