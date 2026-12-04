package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import com.example.jurnalkebunkampus.data.SumberDaftarTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.flow.StateFlow

// ViewModel layar daftar: layar hanya membaca, data diambil dari sumber palsu
class DaftarTanamanViewModel : ViewModel() {
    val daftar: StateFlow<List<Tanaman>> = SumberDaftarTanaman.daftar
}
