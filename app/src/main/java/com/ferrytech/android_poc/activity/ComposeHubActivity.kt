package com.ferrytech.android_poc.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ferrytech.android_poc.navigation.AppNavigation
import com.ferrytech.android_poc.ui.screens.CoroutineScreen
import com.ferrytech.android_poc.ui.screens.CounterPOC
import com.ferrytech.android_poc.ui.view.DispatcherScreen
import com.ferrytech.android_poc.ui.screens.StateFlowPoc
import com.ferrytech.android_poc.ui.view.AttendanceScreen
import com.ferrytech.android_poc.ui.view.EmployeeScreen

data class ComposePocItem(
    val title: String,
    val route: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
class ComposeHubActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
                color = MaterialTheme.colorScheme.background
            ) {
                NavHost(navController = navController, startDestination = "hub_menu") {
                    composable("hub_menu") {
                        ComposeHubMenuScreen(
                            onItemSelected = { route ->
                                navController.navigate(route)
                            },
                            onBack = {finish()}
                        )
                    }
                    composable("navigation") {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("Navigation POC") },
                                    navigationIcon = {
                                        Button(onClick = { navController.popBackStack() }) {
                                            Text("Back")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            Box(modifier = Modifier.padding(padding)) {
                                AppNavigation()
                            }
                        }
                    }
                    composable("viewmodel_stateflow") {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("ViewModel & StateFlow POC") },
                                    navigationIcon = {
                                        Button(onClick = { navController.popBackStack() }) {
                                            Text("Back")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(padding)
                                    .verticalScroll(rememberScrollState())
                                    .padding(16.dp)
                            ) {
                                CounterPOC()
                                Spacer(modifier = Modifier.height(24.dp))
                                StateFlowPoc()
                                Spacer(modifier = Modifier.height(24.dp))
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp)) {
                                    AttendanceScreen()
                                }
                                Spacer(modifier = Modifier.height(24.dp))
                                Box(modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp)) {
                                    EmployeeScreen()
                                }
                            }
                        }
                    }
                    composable("coroutines") {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("Coroutines POC") },
                                    navigationIcon = {
                                        Button(onClick = { navController.popBackStack() }) {
                                            Text("Back")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            Box(modifier = Modifier.padding(padding)) {
                                CoroutineScreen()
                            }
                        }
                    }
                    composable("counter") {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("Counter POC") },
                                    navigationIcon = {
                                        Button(onClick = { navController.popBackStack() }) {
                                            Text("Back")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            Box(modifier = Modifier.padding(padding)) {
                                CounterPOC()
                            }
                        }
                    }
                    composable("dispatcher") {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("Dispatcher POC") },
                                    navigationIcon = {
                                        Button(onClick = { navController.popBackStack() }) {
                                            Text("Back")
                                        }
                                    }
                                )
                            }
                        ) { padding ->
                            Box(modifier = Modifier.padding(padding)) {
                                DispatcherScreen()
                            }
                        }
                    }

                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComposeHubMenuScreen(
    onItemSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    val pocs = listOf(
        ComposePocItem("Navigation POC", "navigation", "Multi-screen navigation with NavHost"),
        ComposePocItem("ViewModel & StateFlow POC", "viewmodel_stateflow", "State management with ViewModel, StateFlow & LazyLists"),
        ComposePocItem("Counter POC", "counter", "mutableStateOf, remember, counter viewmodel"),
        ComposePocItem("Coroutines POC", "coroutines", "Background jobs, launch and cancellation"),
        ComposePocItem("Dispatcher POC", "dispatcher", "Coroutine dispatcher control, IO, MAIN, DEFAULT, UnConfined, withContext, Structured Concurrency,Cancellation and exception Propagation")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jetpack Compose Hub") },
                navigationIcon = {
                    Button(onClick = onBack) {
                        Text("Exit")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(pocs) { poc ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onItemSelected(poc.route) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(text = poc.title, fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = poc.description, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}
