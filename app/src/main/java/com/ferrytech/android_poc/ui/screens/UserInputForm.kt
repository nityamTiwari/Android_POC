package com.ferrytech.android_poc.ui.screens

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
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
