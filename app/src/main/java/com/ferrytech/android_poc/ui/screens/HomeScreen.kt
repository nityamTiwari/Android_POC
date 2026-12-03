package com.ferrytech.android_poc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect

@Composable
fun HomeScreen(
    onNavigate: () -> Unit
) {
    DisposableEffect(Unit) {

        Log.d("ScreenLifecycle", "Home Screen Created")

        onDispose {
            Log.d("ScreenLifecycle", "Home Screen Disposed")
        }
    }
    Column {
        Text("Home Screen")

        Button(onClick = onNavigate) {
            Text("Go to Profile")
        }
    }
}