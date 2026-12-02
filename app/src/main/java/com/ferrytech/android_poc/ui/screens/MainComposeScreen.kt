package com.ferrytech.android_poc.ui.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.ferrytech.android_poc.R

@Preview(showBackground = true)
@Composable
fun Greeting(name : String = "Android", modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello $name")
        Text("Welcome to Android")
        Text("Learning Android")
    }
}

@Preview(showBackground = true)
@Composable
fun UserInfo(){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Nityam")
        Text("Android Engineer")
        Text("India")
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileBox(){
    Column() {
        Box(){
            Column() {
                Text("Profile Background")
                Text("Profile Background")
            }
            Text(
                text = "N",
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
        Box(modifier = Modifier.size(100.dp)){
            Text(
                text = "Top Left",
                modifier = Modifier.align(Alignment.TopStart)
            )

            Text(
                text = "Center",
                modifier = Modifier.align(Alignment.Center)
            )

            Text(
                text = "Bottom Right",
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun profileText(){
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Maya Chen")
        Text("Android developer")
        Text("Lisbon")
    }
}

@Preview(showBackground = true)
@Composable
fun Rows(){
    Row(
        modifier = Modifier.width(300.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Points", modifier = Modifier.weight(1f))
        Text("250", modifier = Modifier.weight(2f))
    }
}

@Preview(showBackground = true)
@Composable
fun Boxes(){
    Box(modifier = Modifier.size(96.dp)){
        Text("MC", modifier = Modifier.align(Alignment.Center))
        Text("3", modifier = Modifier.align(Alignment.TopEnd))
    }
}

@Preview(showBackground =true )
@Composable
fun Images(){
    Image(
        painter = painterResource(R.drawable.a),
        contentDescription = "Profile image",
        modifier = Modifier.size(100.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun IconsUI(){
        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Home"
        )
        Text(
            text = "Hello Icon"
            )
}

@Composable
fun Btn(){
    Button(onClick = {
        println("Button Clicked")
    }){
        Text("Profile Button")
    }
}

@Preview(showBackground =  true)
@Composable
fun Cards(){
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray
        )
    ){
        Column() {
            Text("Compose")
            Text("Practice")        }
    }
}
@Preview(showBackground = true)
@Composable
private fun Greet(){
    Text(text = "Hello Nityam")
}

@Composable
fun InputScreen() {

    var name by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter your name") }
        )

        Text(
            text = "Hello, $name"
        )
    }
}

@Composable
fun ContactCard() {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(modifier = Modifier.padding(start = 16.dp)) {
            Text("Maya Chen")
            Text("Android developer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TopicList() {

    val topics = listOf(
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Jetpack Compose",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider"
    )

    LazyColumn() {
        items(topics) { topic ->
            TopicItem(topic)
        }
    }
}

@Composable
fun TopicItem(topic :String){

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = topic,
            modifier =  Modifier.padding(16.dp)
        )
    }
}

@Composable
fun TopicLazyRow(){
    val topics = listOf(
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Jetpack Compose",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider",
        "Activity",
        "Intent",
        "Broadcast Receiver",
        "Service",
        "Content Provider"
    )


    LazyRow(){
        items(topics) {
            topics ->
            TopicItem(topics)
        }
    }
}

@SuppressLint("UnrememberedMutableState")
@Composable
fun Recomposition(){
    var count by remember{mutableStateOf(0)}
    val TAG = "MY_STATE"

    Column(
        Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
         Text(
             text = "$count",
             color = Color.Gray,
             fontSize = 20.sp,
             textAlign = TextAlign.End
         )
        Row() {
            Button(
                onClick = {
                    count++
                    Log.d(TAG, "Recomposition: $count")
                }
            ) {
                Text("Increase")

            }
            Button(
                onClick = {
                    if(count > 0) {
                        count--
                    }
                    Log.d(TAG, "Recomposition: $count")
                }
            ) {
                Text("Decrease")
            }
            Button(
                onClick = {
                    if(count > 0){
                       count = 0
                    }
                    Log.d(TAG, "Recomposition: $count")
                }
            ) {
                Text("Reset")
            }
        }
    }
}

@Composable
fun Recomposition2(){
    var count by rememberSaveable{mutableStateOf(0)}
    val TAG = "MY_STATE"

    Column() {
        Text(
            text = "$count",
            color = Color.Gray,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Button(
            onClick = {
                count++
                Log.d(TAG, "Recomposition: $count")
            }
        ) {
            Text("Increase")

        }
        Button(
            onClick = {
                count--
                Log.d(TAG, "Recomposition: $count")
            }
        ) {
            Text("Decrease")
        }
    }
}

@Composable
fun CounterScreen(){
    var count by remember {
        mutableStateOf(0)
    }

    CounterUI(
        count = count,
        onIncrement = { count++}
    )
}

@Composable
fun CounterUI(
    count : Int,
    onIncrement: () -> Unit
){
      Column(
          Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally
      ){
          Text("Count : $count",
              color = Color.Yellow,
              fontSize = 20.sp)

          Button(onClick = onIncrement) {
              Text("Increment")
          }
      }
}

