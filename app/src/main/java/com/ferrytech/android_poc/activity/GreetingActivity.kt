package com.ferrytech.android_poc.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import com.ferrytech.android_poc.ui.screens.InputScreen
import com.ferrytech.android_poc.ui.screens.UserInfo
import com.ferrytech.android_poc.ui.screens.userInput


class GreetingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            Box(modifier = Modifier.safeDrawingPadding()) {
                userInput()
            }
        }
    }
}