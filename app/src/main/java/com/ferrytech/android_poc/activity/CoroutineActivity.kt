package com.ferrytech.android_poc.activity

import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.ferrytech.android_poc.R
import com.ferrytech.android_poc.ui.screens.CoroutineScreen
import com.ferrytech.android_poc.ui.screens.CounterPOC
import com.ferrytech.android_poc.ui.screens.CounterScreen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CoroutineActivity : AppCompatActivity() {
    private val TAG : String = "MY_COROUTINE"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Background Thread
        Thread{
            Log.d(TAG, "onCreate: Background Thread Start ")

            Thread.sleep(3000)

            Log.d(TAG, "onCreate: Background Thread finished")
        }.start()

        // Coroutine Thread
        lifecycleScope.launch {
            Log.d(TAG, "onCreate: Coroutine Started")

            delay(3000)

            Log.d(TAG, "onCreate: Coroutine finished")
        }

        setContent{
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
            ){
//                CounterPOC()
                CoroutineScreen()
            }
        }
    }
}