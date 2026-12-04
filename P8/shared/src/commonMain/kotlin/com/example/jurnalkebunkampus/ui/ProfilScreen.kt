package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jurnalkebunkampus.data.BASE_URL
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman

// Profil kelompok pengelola kebun dan ringkasan tanaman
@Composable
fun ProfilScreen(semua: List<Tanaman>?) { // null = data server belum ada
    val disemai = remember(semua) { semua?.count { it.status is StatusTanaman.Disemai } }
    val tumbuh = remember(semua) { semua?.count { it.status is StatusTanaman.Tumbuh } }
    val dipanen = remember(semua) { semua?.count { it.status is StatusTanaman.Dipanen } }

    Column(Modifier.fillMaxSize()) {
        KepalaLayar("Profil", "Kelompok 5 · Pengelola kebun kampus")
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KartuPutih {
                Text("Anggota", fontWeight = FontWeight.Bold)
                Text("Bela Citra Permata Sari (124140051)")
                Text("Divania Rosanti Carviogriffa Munthe (124140027)")
            }
            KartuPutih {
                Text("Ringkasan kebun", fontWeight = FontWeight.Bold)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Angka("Disemai", disemai)
                    Angka("Tumbuh", tumbuh)
                    Angka("Dipanen", dipanen)
                }
            }
            KartuPutih {
                Text("Sumber data", fontWeight = FontWeight.Bold)
                Text(BASE_URL, color = Color.Gray, fontSize = 12.sp)
            }
            KartuPutih {
                Text("Tentang aplikasi", fontWeight = FontWeight.Bold)
                Text(
                    "JurnalKebunKampus mencatat tanaman dan perkembangannya di kebun kampus ITERA.",
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
private fun KartuPutih(isi: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { isi() }
    }
}

@Composable
private fun Angka(label: String, nilai: Int?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(nilai?.toString() ?: "-", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Hijau)
        Text(label, color = Color.Gray, fontSize = 12.sp)
    }
}
