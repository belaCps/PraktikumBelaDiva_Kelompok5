package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman

@Composable
fun LayarUtama(
    semua: List<Tanaman>,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    pesan: String? = null,
    cobaLagi: () -> Unit = {}
) {
    // Layar ini tidak kenal nav: cukup menerima lambda, sama seperti event naik di minggu 4
    // Olah sebelum tampil: tanaman terbaru ditanam di atas.
    // Format tanggal ISO (yyyy-MM-dd), jadi urutan teks sama dengan urutan waktu.
    val terbaru = remember(semua) { semua.sortedByDescending { it.tanggalTanam } }
    val sudahDipanen = remember(semua) { semua.count { it.status is StatusTanaman.Dipanen } }

    Scaffold(
        containerColor = Krem,
        floatingActionButton = {
            // Aksi utama: membuka form tambah tanaman
            FloatingActionButton(
                onClick = bukaForm,
                containerColor = Hijau,
                contentColor = Color.White
            ) {
                Text("+", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(HijauTua, Hijau)))
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Column {
                    Text(
                        "JurnalKebunKampus",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${semua.size} tanaman, $sudahDipanen sudah dipanen",
                        color = Daun,
                        fontSize = 14.sp
                    )
                }
            }
            if (pesan != null) PitaOffline(pesan, cobaLagi)
            DaftarTanaman(
                semua = terbaru,
                onPilih = { bukaDetail(it.id) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
