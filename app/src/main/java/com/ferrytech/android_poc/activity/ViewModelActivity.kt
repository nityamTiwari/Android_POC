package com.ferrytech.android_poc.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ferrytech.android_poc.ui.screens.CounterPOC
import com.ferrytech.android_poc.ui.screens.StateFlowPoc
import com.ferrytech.android_poc.ui.view.AttendanceScreen
import com.ferrytech.android_poc.ui.view.EmployeeScreen

class ViewModelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "COUNTER POC",
                        fontSize = 18.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    CounterPOC()

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = "STATE-FLOW POC",
                        fontSize = 18.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    StateFlowPoc()

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = "ATTENDANCE SCREEN",
                        fontSize = 18.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
                        AttendanceScreen()
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = "EMPLOYEE SCREEN",
                        fontSize = 18.sp,
                        color = Color.DarkGray,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
                        EmployeeScreen()
                    }
                }
            }
        }
    }
}
