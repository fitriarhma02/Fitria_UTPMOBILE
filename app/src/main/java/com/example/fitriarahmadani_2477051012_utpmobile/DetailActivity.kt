package com.example.fitriarahmadani_2477051012_utpmobile

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val judul = intent.getStringExtra("judul")
        val author = intent.getStringExtra("author")
        val deskripsi = intent.getStringExtra("deskripsi")
        val gambar = intent.getIntExtra("gambar", 0)

        setContent {
            DetailScreen(judul!!, author!!, deskripsi!!, gambar)
        }
    }
}

@Composable
fun DetailScreen(judul: String, author: String, deskripsi: String, gambar: Int) {
    val context = LocalContext.current
    val activity = context as Activity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color(0xFFFF6B3D),
                modifier = Modifier.clickable { activity.finish() }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text("Detail Story", color = Color.White)
        }

        Image(
            painter = painterResource(id = gambar),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(judul, color = Color(0xFFFF6B3D), fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(author, color = Color(0xFFFF6B3D))

            Spacer(modifier = Modifier.height(12.dp))

            Text(deskripsi, color = Color.White)

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { activity.finish() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B3D))
            ) {
                Text("Start Reading", color = Color.Black)
            }
        }
    }
}