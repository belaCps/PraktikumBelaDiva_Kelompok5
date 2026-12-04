package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.data.SumberOffline
import com.example.jurnalkebunkampus.data.pesanUntuk
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Daftar selalu dibaca dari database. muat() hanya menyegarkan isi database dari server.
class DaftarTanamanViewModel(
    private val sumber: SumberOffline<Tanaman> = Penyedia.tanaman
) : ViewModel() {

    private data class Penyegaran(val berjalan: Boolean, val galat: String? = null)

    private val penyegaran = MutableStateFlow(Penyegaran(berjalan = true))
    private var tugas: Job? = null

    val uiState: StateFlow<DaftarUiState> =
        combine(sumber.pantauSemua(), penyegaran) { daftar, p ->
            when {
                daftar.isNotEmpty() -> DaftarUiState.Berhasil(
                    daftar,
                    p.galat?.let { "$it Menampilkan data terakhir." }
                )
                p.berjalan -> DaftarUiState.Memuat
                p.galat != null -> DaftarUiState.Gagal(p.galat)
                else -> DaftarUiState.Berhasil(daftar)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DaftarUiState.Memuat)

    // Dipanggil saat layar tampil (LaunchedEffect) dan oleh tombol Coba lagi
    fun muat() {
        if (tugas?.isActive == true) return
        tugas = viewModelScope.launch {
            penyegaran.value = Penyegaran(berjalan = true)
            penyegaran.value = try {
                sumber.segarkan()
                Penyegaran(berjalan = false)
            } catch (e: CancellationException) {
                throw e // pembatalan coroutine jangan ditelan
            } catch (e: Exception) {
                Penyegaran(berjalan = false, galat = pesanUntuk(e))
            }
        }
    }
}
