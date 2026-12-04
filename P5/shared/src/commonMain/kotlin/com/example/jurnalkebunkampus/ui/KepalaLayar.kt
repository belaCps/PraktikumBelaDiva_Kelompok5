package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Header hijau yang dipakai semua layar.
// Kalau kembali tidak null, muncul tombol panah kembali (untuk layar turunan seperti detail dan form).
@Composable
fun KepalaLayar(
    judul: String,
    subjudul: String? = null,
    kembali: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(HijauTua, Hijau)))
            .padding(horizontal = 12.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (kembali != null) {
            IconButton(onClick = kembali) { IkonKembali(Color.White) }
        }
        Column(Modifier.padding(start = if (kembali == null) 8.dp else 0.dp)) {
            Text(judul, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            if (subjudul != null) Text(subjudul, color = Daun, fontSize = 14.sp)
        }
    }
}
