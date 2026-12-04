package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.data.Sumber
import com.example.jurnalkebunkampus.data.pesanUntuk
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Tiga keadaan layar detail
sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ditemukan(val tanaman: Tanaman) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState // termasuk 404 "tidak ditemukan"
}

// Layar detail hanya menerima id, lalu ViewModel mengambil datanya sendiri dari server (GET /tanaman/{id})
class DetailTanamanViewModel(
    private val id: Int,
    private val sumber: Sumber<Tanaman> = Penyedia.tanaman
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            _uiState.value = try {
                DetailUiState.Ditemukan(sumber.ambil(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
