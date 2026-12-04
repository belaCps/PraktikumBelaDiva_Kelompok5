package com.example.jurnalkebunkampus.ui

import com.example.jurnalkebunkampus.ai.SaranTanaman

// Empat keadaan layar Asisten
sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranTanaman) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
