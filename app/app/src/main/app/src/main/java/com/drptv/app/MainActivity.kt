package com.drptv.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DrptvApp() }
    }
}

@Composable
fun DrptvApp() {
    val green = Color(0xFF2ECC71)
    val purple = Color(0xFF8E44AD)

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF12001F)).padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("▶ Drptv", color = green, fontSize = 56.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Xtream Codes  •  M3U  •  QR Code", color = Color.White, fontSize = 20.sp)
        Spacer(Modifier.height(35.dp))

        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = green), modifier = Modifier.width(360.dp).height(60.dp)) {
            Text("Login ku QR Code", color = Color.Black, fontSize = 20.sp)
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = purple), modifier = Modifier.width(360.dp).height(60.dp)) {
            Text("Xtream Codes", fontSize = 20.sp)
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = purple), modifier = Modifier.width(360.dp).height(60.dp)) {
            Text("M3U Playlist", fontSize = 20.sp)
        }
    }
}
