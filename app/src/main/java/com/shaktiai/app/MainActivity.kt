
package com.shaktiai.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B0815)
private val Panel = Color(0xFF191329)
private val Purple = Color(0xFFB99AFF)
private val Cyan = Color(0xFF71E5F5)
private val Muted = Color(0xFFAAA3BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShaktiAIApp(
                onStartBubble = {
                    if (Settings.canDrawOverlays(this)) {
                        startService(Intent(this, FloatingBubbleService::class.java))
                    } else {
                        startActivity(
                            Intent(
                                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                Uri.parse("package:$packageName")
                            )
                        )
                    }
                },
                onStopBubble = {
                    stopService(Intent(this, FloatingBubbleService::class.java))
                }
            )
        }
    }
}

@Composable
fun ShaktiAIApp(
    onStartBubble: () -> Unit,
    onStopBubble: () -> Unit
) {
    var message by remember { mutableStateOf("") }
    var agentMode by remember { mutableStateOf(false) }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF171027),
                            Background,
                            Color(0xFF080D19)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(17.dp))
                            .background(
                                Brush.linearGradient(listOf(Purple, Cyan))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.SmartToy,
                            contentDescription = "AI Robot",
                            tint = Background,
                            modifier = Modifier.size(31.dp)
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "SHAKTI AI",
                            color = Color.White,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "YOUR PERSONAL AI ASSISTANT",
                            color = Muted,
                            fontSize = 9.sp,
                            letterSpacing = 1.5.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFF18352F))
                            .padding(horizontal = 11.dp, vertical = 7.dp)
                    ) {
                        Text("● ONLINE", color = Cyan, fontSize = 10.sp)
                    }
                }

                Spacer(Modifier.height(25.dp))

                Text(
                    "Hello, I'm Shakti.",
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Your phone, your AI assistant.",
                    color = Muted,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(20.dp))

                GlassPanel {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF302449)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.Visibility,
                                contentDescription = null,
                                tint = Cyan,
                                modifier = Modifier.size(25.dp)
                            )
                        }

                        Spacer(Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "SCREEN AGENT",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                "Screen understanding mode",
                                color = Muted,
                                fontSize = 11.sp
                            )
                        }

                        Switch(
                            checked = agentMode,
                            onCheckedChange = { agentMode = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Background,
                                checkedTrackColor = Cyan
                            )
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Text(
                        if (agentMode)
                            "Screen Agent selected. Screen capture permission is not connected yet."
                        else
                            "Turn this on when you want ShaktiAI to understand your screen.",
                        color = Muted,
                        fontSize = 11.sp
                    )
                }

                Spacer(Modifier.height(14.dp))

                GlassPanel {
                    Text(
                        "FLOATING ASSISTANT",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        "Keep your AI assistant above other apps.",
                        color = Muted,
                        fontSize = 12.sp
                    )

                    Spacer(Modifier.height(14.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onStartBubble,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple
                            ),
                            shape = RoundedCornerShape(13.dp)
                        ) {
                            Icon(
                                Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = Background
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("START", color = Background)
                        }

                        OutlinedButton(
                            onClick = onStopBubble,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(13.dp)
                        ) {
                            Icon(
                                Icons.Filled.PowerSettingsNew,
                                contentDescription = null,
                                tint = Cyan
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("STOP", color = Cyan)
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))

                GlassPanel {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.SmartToy,
                            contentDescription = null,
                            tint = Purple,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(Modifier.width(9.dp))
                        Text(
                            "SH A K T I  AI",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(13.dp))

                    Text(
                        "Namaste! Main ShaktiAI hoon. Aap mujhse kuch bhi pooch sakte hain.",
                        color = Color.White,
                        fontSize = 14.sp
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "AI connection abhi setup hona baaki hai.",
                        color = Cyan,
                        fontSize = 11.sp
                    )
                }

                Spacer(Modifier.height(14.dp))

                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Ask ShaktiAI anything...", color = Muted)
                    },
                    shape = RoundedCornerShape(17.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Purple,
                        unfocusedBorderColor = Color(0xFF514365),
                        cursorColor = Cyan
                    ),
                    trailingIcon = {
                        Icon(
                            Icons.Filled.Send,
                            contentDescription = "Send",
                            tint = Cyan
                        )
                    }
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(onClick = {}) {
                        Text("PHOTO", color = Purple, fontSize = 11.sp)
                    }
                    OutlinedButton(onClick = {}) {
                        Icon(
                            Icons.Filled.Mic,
                            contentDescription = null,
                            tint = Cyan
                        )
                        Text(" VOICE", color = Cyan, fontSize = 11.sp)
                    }
                    Text(
                        "VERSION 2.0",
                        color = Muted,
                        fontSize = 10.sp,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF251C39),
                        Color(0xFF171426)
                    )
                )
            )
            .border(
                1.dp,
                Color(0xFF51416B),
                RoundedCornerShape(22.dp)
            )
            .padding(17.dp),
        content = content
    )
}
