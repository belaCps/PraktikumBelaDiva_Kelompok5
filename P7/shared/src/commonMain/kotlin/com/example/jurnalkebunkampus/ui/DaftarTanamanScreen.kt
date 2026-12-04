package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Layar memilih tampilan dengan when. LayarUtama (daftar kartu) dari minggu 3-5 dipakai tanpa diubah.
@Composable
fun DaftarTanamanScreen(
    state: DaftarUiState,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    cobaLagi: () -> Unit
) {
    when (state) {
        DaftarUiState.Memuat -> Column(Modifier.fillMaxSize()) {
            KepalaLayar("JurnalKebunKampus", "Mengambil data tanaman")
            TampilanMemuat()
        }
        is DaftarUiState.Berhasil ->
            LayarUtama(state.tanaman, bukaDetail, bukaForm, state.pesan, cobaLagi)
        is DaftarUiState.Gagal -> Column(Modifier.fillMaxSize()) {
            KepalaLayar("JurnalKebunKampus", "Data belum bisa diambil")
            PesanGagal(state.pesan, cobaLagi)
        }
    }
}
