package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

// View: hanya membaca uiState dan meneruskan aksi pengguna, tanpa aturan bisnis
@Composable
fun FormTanamanScreen(
    onSelesai: () -> Unit,
    onBatal: () -> Unit,
    vm: FormTanamanViewModel = viewModel { FormTanamanViewModel() }
) {
    val state by vm.uiState.collectAsState()

    // Setelah tersimpan: kembali ke daftar, lalu kosongkan form
    LaunchedEffect(state.tersimpan) {
        if (state.tersimpan) {
            onSelesai()
            vm.selesaiDitangani()
        }
    }

    Scaffold(containerColor = Krem) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(HijauTua, Hijau)))
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Text(
                    "Tanaman baru",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KolomTeks("Nama tanaman", state.nama, vm::ubahNama)
                KolomTeks("Jenis (Sayuran, Buah, Rempah)", state.jenis, vm::ubahJenis)
                KolomTeks("Petak", state.petak, vm::ubahPetak)
                KolomTeks(
                    label = "Tanggal tanam (yyyy-MM-dd)",
                    value = state.tanggalTanam,
                    onValueChange = vm::ubahTanggal,
                    pesanError = if (state.tanggalTanam.isNotEmpty() && !state.tanggalValid)
                        "Format harus yyyy-MM-dd, contoh 2026-12-04" else null
                )
                KolomTeks("Penanggung jawab", state.penanggungJawab, vm::ubahPenanggungJawab)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onBatal,
                        enabled = !state.sedangMenyimpan,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Batal")
                    }
                    Button(
                        onClick = vm::simpan,
                        enabled = state.bisaSimpan,
                        colors = ButtonDefaults.buttonColors(containerColor = Hijau),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (state.sedangMenyimpan) "Menyimpan" else "Simpan")
                    }
                }
            }
        }
    }
}
