package com.ferrytech.android_poc.ui.screens

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateBounds
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ferrytech.android_poc.ui.viewmodel.ComposeViewModel
import com.ferrytech.android_poc.ui.viewmodel.CounterViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.launch
import kotlinx.coroutines.selects.select
import kotlin.math.log

@Preview(showBackground = true)
@Composable
fun userInput(){
    Column() {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = "CREATE PROFILE",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = "Enter Basic Detail",
                color = Color.White,
                fontSize = 12.sp
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth()
        ){
            var name by remember {
                mutableStateOf("")
            }
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = {name = it},
                label = {Text(text = "Name")},
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,         // Typed text when field is active
                    unfocusedTextColor = Color.White,       // Typed text when field is not active
                    cursorColor = Color.White,              // Blinking cursor color
                    focusedBorderColor = Color.White,       // Outline color when focused
                    unfocusedBorderColor = Color.LightGray, // Outline color when unfocused
                    focusedLabelColor = Color.White,        // Label color when focused
                    unfocusedLabelColor = Color.LightGray   // Label color when unfocused
                )
            )

            var email by remember {
                mutableStateOf("")
            }

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = email,
                onValueChange = {email = it},
                label = {Text("Email")},
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,         // Typed text when field is active
                    unfocusedTextColor = Color.White,       // Typed text when field is not active
                    cursorColor = Color.White,              // Blinking cursor color
                    focusedBorderColor = Color.White,       // Outline color when focused
                    unfocusedBorderColor = Color.LightGray, // Outline color when unfocused
                    focusedLabelColor = Color.White,        // Label color when focused
                    unfocusedLabelColor = Color.LightGray   // Label color when unfocused
                )

            )

            var aboutMe by remember {
                mutableStateOf("")
            }

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = aboutMe,
                onValueChange = {aboutMe = it},
                label = {Text("About Me")},
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,         // Typed text when field is active
                    unfocusedTextColor = Color.White,       // Typed text when field is not active
                    cursorColor = Color.White,              // Blinking cursor color
                    focusedBorderColor = Color.White,       // Outline color when focused
                    unfocusedBorderColor = Color.LightGray, // Outline color when unfocused
                    focusedLabelColor = Color.White,        // Label color when focused
                    unfocusedLabelColor = Color.LightGray   // Label color when unfocused
                )
            )

            var submittedInfo by remember { mutableStateOf("") }

            OutlinedButton(
                onClick = {
                    submittedInfo = "Submitted Profile:\nName: $name\nEmail: $email\nAbout Me: $aboutMe"
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Blue,              // Sets text & icon color
                    containerColor = Color.White,           // Sets background color (default is Transparent)
                    disabledContentColor = Color.Gray,      // Sets text color when enabled = false
                    disabledContainerColor = Color.LightGray // Sets background when enabled = false
                )

            ) {
                Text(
                    text = "Submit",
                    fontWeight = FontWeight.Bold
                )
            }

            if (submittedInfo.isNotBlank()) {
                Text(
                    text = submittedInfo,
                    color = Color.White,
                    modifier = Modifier.padding(top = 16.dp),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun HomeScreen(){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "ClockedIn",)
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {}
            ) {
                Text("+")
            }
        },
        bottomBar = {
            BottomAppBar {
                TextButton(onClick = {}) {
                    Text(text = "Save")
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Welcome To Compose",
            )
            DialogExample()
            BottomSheetExample()
//            DrawerExample()
        }
    }
}

@Composable
fun DialogExample() {
    var showDialog by remember {
        mutableStateOf(false)
    }

    Button(onClick = { showDialog = true }) {
        Text("Delete Account")
    }

    if(showDialog){
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {Text(text = "Delete Account")},
            text = {Text(text = "Are you sure to delete your account")},
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("yes")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("Cancel")
                }
            }


        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetExample(){
    var showSheet by remember{
        mutableStateOf(false)
    }

    Button(onClick = {
        showSheet = true
    }) {
        Text("Open Bottom Sheet")
    }

    if(showSheet){
        ModalBottomSheet(
            onDismissRequest = {
                showSheet = false
            }
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Choose a Option")
                TextButton(onClick = {
                    showSheet = false
                }) {
                    Text("camera")
                }
                TextButton(onClick = {
                    showSheet = false
                }) {
                    Text("Gallery")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerExample() {
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    "My App",
                    modifier = Modifier.padding(16.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Profile") },
                    selected = false,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Home") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Open drawer"
                            )
                        }
                    }
                )
            }
        ) { padding ->
            Text(
                "Welcome",
                modifier = Modifier.padding(padding)
            )
            VisibilityAnimation()
            ColorAnimation()
        }
    }
}

@Composable
fun CoroutinesPOC(){
    val scope = rememberCoroutineScope()
    val TAG = "MY_TAG"

    Button(
        onClick = {
            scope.launch {
                delay(2000)
                Log.d(TAG, "CoroutinesPOC: after delay ")
            }
            Log.d(TAG, "CoroutinesPOC: Outside coroutines")
        }
    ){
        Text("Start Task")
    }
}

@Composable
fun VisibilityAnimation(){
    var visible by remember {
        mutableStateOf(false)
    }

    Column {
        Button(
            onClick = {
                visible = !visible
            }
        ) {
            Text("Toggle Visibility")
        }

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + slideInVertically(),
            exit = fadeOut() + slideOutHorizontally()
        ){
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(Color.Green)
            )
        }
    }

}

@Composable
fun ColorAnimation(){
    var selected by remember{
        mutableStateOf(false)
    }

    val color by animateColorAsState(
        targetValue = if(selected) Color.Green else Color.Red,
        label = "Color"
        )

    Box(
        modifier = Modifier
            .size(150.dp)
            .background(color)
            .clickable{
                selected = !selected
            }
    )
}

@Composable
fun CounterPOC(
    viewmodel : CounterViewModel = viewModel()
){

    val count by viewmodel.count.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier.fillMaxWidth()
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
       Text(text = "Count : $count",
           color = Color.Red,
           fontSize = 30.sp)

        Button(
            onClick = {
                viewmodel.increment()
            }
        ) {
            Text("Increment")
        }

        Button(
            onClick = {viewmodel.decrement()}
        ) {
            Text("Decrement")
        }
    }
}


@Composable
fun StateFlowPoc(
    viewmodel: ComposeViewModel = viewModel()
){

    val count by viewmodel.count.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxWidth()
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Count : ${count.count}",
            color = Color.Red,
            fontSize = 30.sp)

        Button(
            onClick = {
                viewmodel.increment()
            }
        ) {
            Text("Increment")
        }

        Button(
            onClick = {viewmodel.decrement()}
        ) {
            Text("Decrement")
        }
    }
}