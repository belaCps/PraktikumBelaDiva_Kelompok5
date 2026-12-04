package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Tab Asisten masih kosong, fitur AI (saran perawatan tanaman) diisi di minggu 9
@Composable
fun AsistenScreen() {
    Column(Modifier.fillMaxSize()) {
        KepalaLayar("Asisten Kebun", "Fitur AI menyusul di minggu 9")
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IkonAsisten(Hijau)
                Text(
                    "Segera hadir",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    "Nanti asisten bisa memberi saran penyiraman, pemupukan, dan perkiraan panen " +
                        "berdasarkan catatan jurnal tiap tanaman.",
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
