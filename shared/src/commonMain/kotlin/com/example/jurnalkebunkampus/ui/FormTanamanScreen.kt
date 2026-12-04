package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

// View: hanya membaca uiState dan meneruskan aksi pengguna, tanpa aturan bisnis
@Composable
fun FormTanamanScreen(
    onSelesai: (idBaru: Int) -> Unit,
    onBatal: () -> Unit,
    vm: FormTanamanViewModel = viewModel { FormTanamanViewModel() }
) {
    val state by vm.uiState.collectAsState()

    // Setelah tersimpan: buka detail tanaman baru, lalu kosongkan form
    LaunchedEffect(state.idTersimpan) {
        state.idTersimpan?.let { id ->
            onSelesai(id)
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
            KepalaLayar(judul = "Tanaman baru", kembali = onBatal)

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Isian tersimpan otomatis sebagai draf.", style = MaterialTheme.typography.bodySmall)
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

                // Pesan kalau pengiriman ke server gagal
                state.pesanError?.let { pesan ->
                    Text(pesan, color = MaterialTheme.colorScheme.error)
                }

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
                        Text(if (state.sedangMenyimpan) "Mengirim" else "Simpan")
                    }
                }
            }
        }
    }
}
