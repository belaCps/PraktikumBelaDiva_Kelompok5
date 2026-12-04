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

// ViewModel layar daftar: memuat data lewat Sumber (repository), bukan langsung ke Ktor
class DaftarTanamanViewModel(
    private val sumber: Sumber<Tanaman> = Penyedia.tanaman
) : ViewModel() {

    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    // Dipanggil saat layar tampil (LaunchedEffect) dan oleh tombol Coba lagi.
    // Kalau daftar sudah pernah tampil, muat ulang di belakang layar tanpa menampilkan Memuat lagi.
    fun muat() {
        viewModelScope.launch {
            if (_uiState.value !is DaftarUiState.Berhasil) {
                _uiState.value = DaftarUiState.Memuat
            }
            _uiState.value = try {
                DaftarUiState.Berhasil(sumber.semua())
            } catch (e: CancellationException) {
                throw e // pembatalan coroutine jangan ditelan
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
