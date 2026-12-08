package com.ferrytech.android_poc.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ferrytech.android_poc.ui.viewmodel.EmployeeViewModel

@Composable
fun EmployeeScreen(
      viewmodel : EmployeeViewModel = viewModel()
) {

    val state by viewmodel.uistate.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewmodel.loadEmployee()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Employee List")

        LazyColumn() {
           items(state.employeeList){ employee ->
               Text(text = "${employee.id} ---> ${employee.name}")
           }
        }
    }

}