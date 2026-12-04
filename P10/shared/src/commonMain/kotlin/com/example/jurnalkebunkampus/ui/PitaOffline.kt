package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Pesan kecil di atas daftar saat penyegaran gagal. Daftar tetap tampil di bawahnya.
@Composable
fun PitaOffline(pesan: String, onCobaLagi: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Daun)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(pesan, color = CoklatTua, fontSize = 13.sp, modifier = Modifier.weight(1f))
        TextButton(onClick = onCobaLagi) { Text("Coba lagi", color = HijauTua) }
    }
}
