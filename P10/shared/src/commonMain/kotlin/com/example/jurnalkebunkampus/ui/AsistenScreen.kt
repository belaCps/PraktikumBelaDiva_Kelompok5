package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import com.example.jurnalkebunkampus.ai.SaranTanaman
import com.example.jurnalkebunkampus.data.Penyedia

// Tab Asisten (P9): deskripsi bebas menjadi saran nama, jenis, dan kebun.
// AI hanya menyarankan; pengguna mengoreksi, menekan Pakai, lalu menyimpan sendiri di form.
@Composable
fun AsistenScreen(
    bukaForm: () -> Unit,
    vm: AsistenViewModel = koinViewModel(),
    pakaiGemini: Boolean = Penyedia.pakaiGemini
) {
    val ui by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }
    val memuat = ui == AsistenUiState.Memuat

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        KepalaLayar(
            "Asisten Kebun",
            if (pakaiGemini) "Saran dari Gemini" else "Mode palsu (kunci API belum diisi)"
        )

        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Ceritakan tanaman yang baru ditanam. Asisten menyarankan nama, jenis, dan kebunnya.",
                style = MaterialTheme.typography.bodyMedium
            )
            OutlinedTextField(
                value = deskripsi,
                onValueChange = { deskripsi = it.take(500) },
                label = { Text("Deskripsi") },
                placeholder = { Text("contoh: baru nyemai cabe rawit di petak A3 dekat gedung F") },
                minLines = 3,
                enabled = !memuat,
                modifier = Modifier.fillMaxWidth().testTag("kolomDeskripsi")
            )
            Text(
                "Teks ini dikirim ke layanan AI. Jangan tulis NIM, nomor HP, atau data pribadi.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
            Button(
                onClick = { vm.minta(deskripsi) },
                enabled = deskripsi.isNotBlank() && !memuat,
                modifier = Modifier.testTag("tombolMinta"),
                colors = ButtonDefaults.buttonColors(containerColor = Hijau)
            ) {
                Text(if (memuat) "Meminta saran..." else "Minta saran")
            }

            when (val s = ui) {
                AsistenUiState.Kosong -> Unit
                AsistenUiState.Memuat -> CircularProgressIndicator(color = Hijau, modifier = Modifier.size(32.dp))
                is AsistenUiState.Saran -> KartuSaran(
                    saran = s.isi,
                    pakai = { dikoreksi ->
                        vm.pakai(dikoreksi)
                        bukaForm()
                    },
                    abaikan = vm::abaikan
                )
                is AsistenUiState.Gagal -> Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(s.pesan, color = CoklatTua)
                    OutlinedButton(onClick = { vm.minta(deskripsi) }) { Text("Coba lagi") }
                }
            }
        }
    }
}

// Kartu saran: diberi label, setiap kolom bisa diubah, dan tidak tersimpan otomatis
@Composable
private fun KartuSaran(
    saran: SaranTanaman,
    pakai: (SaranTanaman) -> Unit,
    abaikan: () -> Unit
) {
    var nama by remember(saran) { mutableStateOf(saran.nama) }
    var jenis by remember(saran) { mutableStateOf(saran.jenis) }
    var kebun by remember(saran) { mutableStateOf(saran.kebun) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(color = HijauTua, shape = RoundedCornerShape(50)) {
                Text(
                    "Saran AI",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            KolomTeks("Nama tanaman", nama, { nama = it })
            KolomTeks("Jenis", jenis, { jenis = it })
            KolomTeks("Kebun", kebun, { kebun = it })
            if (saran.alasan.isNotBlank()) {
                Text(saran.alasan, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Text(
                "Belum tersimpan. Pakai menyalin isian ke form, lalu kamu yang menekan Simpan.",
                style = MaterialTheme.typography.bodySmall
            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                OutlinedButton(onClick = abaikan) { Text("Abaikan") }
                Button(
                    onClick = { pakai(SaranTanaman(nama, jenis, kebun, saran.alasan)) },
                    enabled = nama.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = Hijau)
                ) { Text("Pakai") }
            }
        }
    }
}
