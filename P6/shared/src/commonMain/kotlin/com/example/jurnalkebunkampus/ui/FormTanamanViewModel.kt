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
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormTanamanViewModel(
    private val sumber: Sumber<Tanaman> = Penyedia.tanaman
) : ViewModel() {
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
        // Validasi sebelum kirim, sekaligus mencegah tekan ganda
        val s = _uiState.value
        if (!s.bisaSimpan) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMenyimpan = true, pesanError = null)
            _uiState.value = try {
                // delay(800) dari minggu 4 kini diganti kirim ke server (POST /tanaman)
                val tersimpan = sumber.kirim(
                    Tanaman(
                        id = 0, // id dibuat server
                        nama = s.nama.trim(),
                        jenis = s.jenis.trim(),
                        petak = s.petak.trim(),
                        tanggalTanam = s.tanggalTanam,
                        penanggungJawab = s.penanggungJawab.trim(),
                        fotoUrl = null
                    )
                )
                FormTanamanUiState(idTersimpan = tersimpan.id)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Isi form tidak dikosongkan, pengguna cukup tekan Simpan lagi
                s.copy(sedangMenyimpan = false, pesanError = pesanUntuk(e))
            }
        }
    }

    // Dipanggil layar setelah berpindah ke detail, supaya form berikutnya kosong lagi
    fun selesaiDitangani() {
        _uiState.value = FormTanamanUiState()
    }
}
