package com.ferrytech.android_poc.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ferrytech.android_poc.R
import com.ferrytech.android_poc.ui.screens.BottomSheetExample
import com.ferrytech.android_poc.ui.screens.CounterPOC
import com.ferrytech.android_poc.ui.screens.CounterScreen

class ViewModelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
            ){
                CounterPOC()

            }
        }
    }

}