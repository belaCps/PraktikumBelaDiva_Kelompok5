package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Tampilan keadaan Memuat
@Composable
fun TampilanMemuat(teks: String = "Memuat data dari server") {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = Hijau)
            Text(teks, color = Color.Gray, modifier = Modifier.padding(top = 12.dp))
        }
    }
}

// Tampilan keadaan Gagal: pesan yang jelas + tombol Coba lagi
@Composable
fun PesanGagal(
    pesan: String,
    onCobaLagi: () -> Unit
) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Gagal memuat", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = CoklatTua)
            Text(pesan, color = Color.Gray, textAlign = TextAlign.Center)
            Button(
                onClick = onCobaLagi,
                colors = ButtonDefaults.buttonColors(containerColor = Hijau)
            ) { Text("Coba lagi") }
        }
    }
}
