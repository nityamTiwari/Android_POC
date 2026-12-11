package com.ferrytech.android_poc.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ferrytech.android_poc.ui.viewmodel.DispatcherViewModel


@Composable
fun DispatcherScreen(
    viewModel : DispatcherViewModel = viewModel()
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier =  Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()),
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
        Button(
            onClick = {
                viewModel.testSwitchDispatcher()
            }
        ) {
            Text("Test Switching Dispatcher")
        }
        Button(
            onClick = {
                viewModel.getTotalAttendance()
            }
        ) {
            Text("Test load Data")
        }
        Button(
            onClick = {viewModel.loadDashboard()}
        ) {
            //parent child relation
            Text("Test structured concurrency")
        }
        Button(
            onClick = {viewModel.testPropagation()}
        ) {
            //parent child relation
            Text("Test Cancellation Propagation")
        }
        Button(
            onClick = {viewModel.testExceptionPropagation()}
        ) {
            Text("Exception Propagation")
        }
        Button(
            onClick = {viewModel.testSupervisorScope()}
        ) {
            Text("Test Supervisor scope")
        }
        Button(
            onClick = {viewModel.testChildCoroutineScope()}
        ) {
            Text("Test Child coroutineScope")
        }
        Button(
            onClick = {viewModel.testExceptionHandler()}
        ) {
            Text("Test CoroutineExceptionHandler")
        }
        Button(
            onClick = {viewModel.runTwoChildren()}
        ) {
            Text("Test different scope child")
        }
        Button(
            onClick = {viewModel.testRaceCondition()}
        ) {
            Text("Test Race Condition")
        }
        Button(
            onClick = {viewModel.testAsyncBuilder()}
        ) {
            Text("Test Async Builder")
        }
        Button(
            onClick = {viewModel.testJoinAwait()}
        ) {
            Text("Test Join & Await")
        }
        Button(
            onClick = {viewModel.testSequentialExecution()}
        ) {
            Text("Test Sequential Execution")
        }
        Button(
            onClick = {viewModel.testParalledExecution()}
        ) {
            Text("Test Parallel Execution")
        }
        Button(
            onClick = {
                if(viewModel.isRunning) {
                    viewModel.cancelJob()
                }else{
                    viewModel.testCancellation()
                }}

        ) {
            Text(text = if (viewModel.isRunning) "Stop Coroutine" else "Start Coroutine")
        }
        Button(
            onClick = {
                viewModel.testTimeOut()
            }

        ) {
            Text("Test time out")
        }
    }
}