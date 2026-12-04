package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.data.SumberDaftarTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormTanamanViewModel : ViewModel() {
    // Private: hanya ViewModel yang boleh mengubah
    private val _uiState = MutableStateFlow(FormTanamanUiState())
    // Publik: layar hanya bisa membaca
    val uiState: StateFlow<FormTanamanUiState> = _uiState.asStateFlow()

    fun ubahNama(teks: String) = _uiState.update { it.copy(nama = teks.take(40)) }
    fun ubahJenis(teks: String) = _uiState.update { it.copy(jenis = teks.take(30)) }
    fun ubahPetak(teks: String) = _uiState.update { it.copy(petak = teks.take(60)) }
    fun ubahTanggal(teks: String) = _uiState.update { it.copy(tanggalTanam = teks.take(10)) }
    fun ubahPenanggungJawab(teks: String) = _uiState.update { it.copy(penanggungJawab = teks.take(40)) }

    fun simpan() {
        // Validasi sebelum simpan, sekaligus mencegah tekan ganda
        if (!_uiState.value.bisaSimpan) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true) }
            delay(800) // pura-pura menunggu server
            val s = _uiState.value
            val idBaru = SumberDaftarTanaman.idBerikutnya()
            SumberDaftarTanaman.tambah(
                Tanaman(
                    id = idBaru,
                    nama = s.nama.trim(),
                    jenis = s.jenis.trim(),
                    petak = s.petak.trim(),
                    tanggalTanam = s.tanggalTanam,
                    penanggungJawab = s.penanggungJawab.trim(),
                    fotoUrl = null
                )
            )
            _uiState.value = FormTanamanUiState(idTersimpan = idBaru)
        }
    }

    // Dipanggil layar setelah berpindah ke detail, supaya form berikutnya kosong lagi
    fun selesaiDitangani() {
        _uiState.value = FormTanamanUiState()
    }
}
