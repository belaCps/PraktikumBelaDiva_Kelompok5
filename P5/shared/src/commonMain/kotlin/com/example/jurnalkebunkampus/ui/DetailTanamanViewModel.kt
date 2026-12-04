package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.data.Sumber
import com.example.jurnalkebunkampus.data.SumberDaftarTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

// Tiga keadaan layar detail
sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ditemukan(val tanaman: Tanaman) : DetailUiState
    data object TidakDitemukan : DetailUiState
}

// Layar detail hanya menerima id, lalu ViewModel mengambil datanya sendiri dari sumber palsu
class DetailTanamanViewModel(
    id: Int,
    sumber: Sumber<Tanaman?> = SumberDaftarTanaman
) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        .map { t -> if (t == null) DetailUiState.TidakDitemukan else DetailUiState.Ditemukan(t) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)
}
