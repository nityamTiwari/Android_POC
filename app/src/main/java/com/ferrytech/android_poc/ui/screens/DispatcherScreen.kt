package com.ferrytech.android_poc.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ferrytech.android_poc.ui.viewmodel.DispatcherViewModel


@Composable
fun DispatcherScreen(
    viewModel : DispatcherViewModel = viewModel()
) {

    Column(
        modifier =  Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {
                viewModel.testDispatcher()
            }
        ) {
            Text("Test Dispatchers")
        }
    }
}