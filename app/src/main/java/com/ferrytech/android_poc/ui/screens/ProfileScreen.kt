package com.ferrytech.android_poc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.graphics.Color


@Composable
fun ProfileScreen(
    onBack : () -> Unit
) {
    DisposableEffect(Unit) {

        Log.d("ScreenLifecycle", "Profile Screen Created")

        onDispose {
            Log.d("ScreenLifecycle", "Profile Screen Disposed")
        }
    }
    Column {
        Text(text = "Profile Screen",
            color = Color.Red)

        Button(
            onClick = onBack
        ) {
            Text("Back to Home")
        }
    }
}