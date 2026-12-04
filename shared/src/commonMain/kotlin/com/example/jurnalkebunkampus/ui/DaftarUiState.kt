package com.example.jurnalkebunkampus.ui

import com.example.jurnalkebunkampus.model.Tanaman

// Tiga keadaan layar daftar. Memuat dan Gagal hanya muncul kalau database masih kosong.
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(
        val tanaman: List<Tanaman>,
        val pesan: String? = null // terisi kalau penyegaran gagal dan yang tampil data terakhir
    ) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
