package com.ferrytech.android_poc.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ferrytech.android_poc.ui.screens.ColorAnimation
import com.ferrytech.android_poc.ui.screens.CoroutinesPOC
import com.ferrytech.android_poc.ui.screens.CounterScreen
import com.ferrytech.android_poc.ui.screens.CounterUI
import com.ferrytech.android_poc.ui.screens.DrawerExample
import com.ferrytech.android_poc.ui.screens.HomeScreen
import com.ferrytech.android_poc.ui.screens.Recomposition
import com.ferrytech.android_poc.ui.screens.Recomposition2
import com.ferrytech.android_poc.ui.screens.VisibilityAnimation
import com.ferrytech.android_poc.ui.screens.userInput

class GreetingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
                contentAlignment = Alignment.Center
            ) {
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    userInput()
//                    Row() {
////                        Recomposition()
//                        CounterScreen()
////                        Recomposition2()//with state and handle configuration change
//                    }
//                }
//                HomeScreen()
//                DrawerExample()
//                CoroutinesPOC()
                VisibilityAnimation()
//                ColorAnimation()
            }
        }
    }
}