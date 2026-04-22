package com.example.praktam_muhamad_arif_2417051045_utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.praktam_muhamad_arif_2417051045_utp.model.Komik
import com.example.praktam_muhamad_arif_2417051045_utp.model.KomikSource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KomikApp()
        }
    }
}

@Composable
fun KomikApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("KomikApp", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Baca komik favorit kamu kapan saja", color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))
        BannerKomik(KomikSource.dummyKomik[0])

        Spacer(modifier = Modifier.height(16.dp))

        Text("Pilihan terbaik untukmu", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))
        LazyRow {
            items(KomikSource.dummyKomik){ komik ->
                ItemKomik(komik)
            }
        }
    }
}

@Composable
fun BannerKomik(komik: Komik) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)

    ) {
        Image(
            painter = painterResource(id = komik.imageRes),
            contentDescription = komik.nama,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                komik.nama,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ItemKomik(komik: Komik) {
    Column(
        modifier = Modifier
            .width(120.dp)
            .padding(end = 8.dp)
    ) {
        Image(
            painter = painterResource(id = komik.imageRes),
            contentDescription = komik.nama,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(160.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            komik.nama,
            fontSize = 12.sp,
            maxLines = 2
        )
    }
}