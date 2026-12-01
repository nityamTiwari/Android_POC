package com.ferrytech.android_poc.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
private fun Greet(){
    Text(text = "Hello Nityam")
}

@Preview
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

