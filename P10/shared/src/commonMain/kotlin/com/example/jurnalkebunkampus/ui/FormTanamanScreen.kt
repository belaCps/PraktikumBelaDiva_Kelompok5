package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import org.koin.compose.viewmodel.koinViewModel
import com.example.jurnalkebunkampus.platform.keGambar
import com.example.jurnalkebunkampus.platform.rememberAmbilFoto
import com.example.jurnalkebunkampus.platform.rememberBukaPengaturan

// View: hanya membaca uiState dan meneruskan aksi pengguna, tanpa aturan bisnis
@Composable
fun FormTanamanScreen(
    onSelesai: (idBaru: Int) -> Unit,
    onBatal: () -> Unit,
    vm: FormTanamanViewModel = koinViewModel()
) {
    val state by vm.uiState.collectAsState()

    // Fitur platform (P8): kamera di Android, pilih berkas di desktop
    val ambilFoto = rememberAmbilFoto { vm.terimaFoto(it) }
    val bukaPengaturan = rememberBukaPengaturan()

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
                KolomTeks("Nama tanaman", state.nama, vm::ubahNama, Modifier.testTag("kolomNama"))
                KolomTeks("Jenis (Sayuran, Buah, Rempah)", state.jenis, vm::ubahJenis, Modifier.testTag("kolomJenis"))
                KolomTeks("Petak", state.petak, vm::ubahPetak, Modifier.testTag("kolomPetak"))
                KolomTeks(
                    label = "Tanggal tanam (yyyy-MM-dd)",
                    value = state.tanggalTanam,
                    onValueChange = vm::ubahTanggal,
                    modifier = Modifier.testTag("kolomTanggal"),
                    pesanError = if (state.tanggalTanam.isNotEmpty() && !state.tanggalValid)
                        "Format harus yyyy-MM-dd, contoh 2026-12-04" else null
                )
                KolomTeks("Penanggung jawab", state.penanggungJawab, vm::ubahPenanggungJawab, Modifier.testTag("kolomPj"))

                FotoBukti(
                    foto = state.fotoBukti,
                    pesanFoto = state.pesanFoto,
                    izinDitolakPermanen = state.izinDitolakPermanen,
                    ambilFoto = ambilFoto,
                    hapusFoto = vm::hapusFoto,
                    bukaPengaturan = bukaPengaturan
                )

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
                        modifier = Modifier.weight(1f).testTag("tombolSimpan")
                    ) {
                        Text(if (state.sedangMenyimpan) "Mengirim" else "Simpan")
                    }
                }
            }
        }
    }
}

// Bagian foto bukti di form. Semua keadaan ditangani di sini:
// belum ada foto, sudah ada foto, izin ditolak, dan izin ditolak permanen.
@Composable
private fun FotoBukti(
    foto: ByteArray?,
    pesanFoto: String?,
    izinDitolakPermanen: Boolean,
    ambilFoto: () -> Unit,
    hapusFoto: () -> Unit,
    bukaPengaturan: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Foto bukti (opsional)", style = MaterialTheme.typography.labelLarge)

        val gambar = remember(foto) { foto?.keGambar() }
        if (gambar != null) {
            Image(
                bitmap = gambar,
                contentDescription = "Foto bukti tanaman",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(180.dp)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = ambilFoto) {
                Text(if (foto == null) "Ambil foto bukti" else "Ganti foto")
            }
            if (foto != null) {
                TextButton(onClick = hapusFoto) { Text("Hapus foto") }
            }
        }

        // Izin ditolak: form tetap berfungsi, hanya fotonya yang tidak ada
        pesanFoto?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = CoklatTua) }
        if (izinDitolakPermanen) {
            TextButton(onClick = bukaPengaturan) { Text("Buka Pengaturan") }
        }
    }
}
