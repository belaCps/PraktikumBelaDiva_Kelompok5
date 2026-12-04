package com.example.jurnalkebunkampus.ui

import com.example.jurnalkebunkampus.model.Tanaman

// Tiga keadaan layar daftar. Dengan sealed interface, "memuat sekaligus gagal" tidak mungkin terjadi,
// dan when yang lupa satu kasus langsung error saat compile.
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val tanaman: List<Tanaman>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
