package com.shaktiai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShaktiAIApp()
        }
    }
}

@Composable
fun ShaktiAIApp() {
    var message by remember { mutableStateOf("") }
    var agentMode by remember { mutableStateOf(false) }

    val bg = Color(0xFF10091F)
    val purple = Color(0xFFB99AFF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(18.dp)
        ) {
            Text(
                "SHAKTI AI",
                color = purple,
                fontSize = 27.sp
            )

            Text(
                "YOUR SMART MOBILE ASSISTANT",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Assistant Mode", color = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = agentMode,
                    onCheckedChange = { agentMode = it }
                )
                Text(
                    if (agentMode) "Agent Mode" else "Assistant",
                    color = purple
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        Color(0xFF241936),
                        RoundedCornerShape(18.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    "Namaste! Main Shakti AI hoon. Aapki kya madad kar sakta hoon?",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Yahan apna message likhein...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = purple,
                    unfocusedBorderColor = Color.Gray
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(onClick = {}) {
                    Text("PHOTO")
                }

                OutlinedButton(onClick = {}) {
                    Text("VOICE")
                }

                Button(
                    onClick = { message = "" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = purple
                    )
                ) {
                    Text("SEND", color = bg)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
