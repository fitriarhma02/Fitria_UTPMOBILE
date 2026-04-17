package com.example.fitriarahmadani_2477051012_utpmobile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.fitriarahmadani_2477051012_utpmobile.StoryModel
import com.example.fitriarahmadani_2477051012_utpmobile.R


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val listStory = listOf(
            StoryModel("You're My Sunshine", "by IniZart", "Dalam hidupnya yang penuh luka, ia tidak pernah menyangka akan bertemu seseorang yang pernah mengubah segalanya. Kehadiran orang itu seperti cahaya kecil di tengah kegelapan, memberi harapan baru untuk kembali percaya pada hidup dan cinta.", R.drawable.gambar1),
            StoryModel("Searching", "by Lbliee", "Ini cerita faith", R.drawable.story2),
            StoryModel("Betweeb Faith and Feeling", "by CheyGojo", "Ini cerita sedih", R.drawable.story3),
            StoryModel("Lost Without You", "by cattocedih", "Cerita terakhir", R.drawable.story4),
            StoryModel("The Last Letter", "by rintikdrndu", "Cerita lainnya", R.drawable.story5)
        )

        setContent {
            HomeScreen(listStory)
        }
    }
}

@Composable
fun HomeScreen(list: List<StoryModel>) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "StoryPedia",
                color = Color(0xFFFF6B3D),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile",
                tint = Color(0xFFFF6B3D),
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        context.startActivity(Intent(context, ProfileActivity::class.java))
                    }
            )
        }

        LazyColumn {
            items(list) { story ->
                StoryItem(story)
            }
        }
    }
}

@Composable
fun StoryItem(story: StoryModel) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .fillMaxWidth()
            .height(170.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x33FF6B3D)
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {

            Image(
                painter = painterResource(id = story.gambar),
                contentDescription = null,
                modifier = Modifier.size(110.dp)
            )

            Column(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .fillMaxWidth()
            ) {
                Text(story.judul, color = Color.White, fontWeight = FontWeight.Bold)
                Text(story.author, color = Color.LightGray)

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        val intent = Intent(context, LoadingActivity::class.java)
                        intent.putExtra("judul", story.judul)
                        intent.putExtra("author", story.author)
                        intent.putExtra("deskripsi", story.deskripsi)
                        intent.putExtra("gambar", story.gambar)
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6B3D)
                    )
                ) {
                    Text("Read Story", color = Color.White)
                }
            }
        }
    }
}