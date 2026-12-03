package com.ferrytech.android_poc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onNavigate : () -> Unit
){
    DisposableEffect(Unit) {

        Log.d("ScreenLifecycle", "Login Screen Created")

        onDispose {
            Log.d("ScreenLifecycle", "Login Screen Disposed")
        }
    }
    Column(
        modifier = Modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Login Screen")

        Button(
            onClick = onNavigate
        ){
            Text("go to home screen")
        }
    }

}