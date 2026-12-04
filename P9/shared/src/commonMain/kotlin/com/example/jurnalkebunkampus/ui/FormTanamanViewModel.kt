package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.data.Sumber
import com.example.jurnalkebunkampus.data.pesanUntuk
import com.example.jurnalkebunkampus.db.DrafQueries
import com.example.jurnalkebunkampus.model.Tanaman
import com.example.jurnalkebunkampus.platform.HasilFoto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormTanamanViewModel(
    private val sumber: Sumber<Tanaman> = Penyedia.tanaman,
    private val draf: DrafQueries = Penyedia.db.drafQueries
) : ViewModel() {
    // Private: hanya ViewModel yang boleh mengubah
    private val _uiState = MutableStateFlow(FormTanamanUiState())
    // Publik: layar hanya bisa membaca
    val uiState: StateFlow<FormTanamanUiState> = _uiState.asStateFlow()

    init {
        pulihkanDraf()
        simpanDrafOtomatis()
    }

    // Isi form yang terakhir diketik dikembalikan saat form dibuka lagi
    private fun pulihkanDraf() {
        draf.ambilDraf().executeAsOneOrNull()?.let { d ->
            _uiState.update {
                it.copy(
                    nama = d.nama,
                    jenis = d.jenis,
                    petak = d.petak,
                    tanggalTanam = d.tanggalTanam,
                    penanggungJawab = d.penanggungJawab
                )
            }
        }
    }

    // Disimpan 500 ms setelah pengguna berhenti mengetik
    @OptIn(FlowPreview::class)
    private fun simpanDrafOtomatis() {
        viewModelScope.launch {
            _uiState
                .map { it.isian() }
                .distinctUntilChanged()
                .debounce(500)
                .collect { tulisDraf(it) }
        }
    }

    private fun FormTanamanUiState.isian() =
        listOf(nama, jenis, petak, tanggalTanam, penanggungJawab)

    private fun tulisDraf(isi: List<String>) {
        if (isi.all { it.isBlank() }) draf.hapusDraf()
        else draf.simpanDraf(isi[0], isi[1], isi[2], isi[3], isi[4])
    }

    // Form ditutup sebelum jeda 500 ms habis: ketikan terakhir tetap disimpan
    override fun onCleared() {
        tulisDraf(_uiState.value.isian())
    }

    fun ubahNama(teks: String) = _uiState.update { it.copy(nama = teks.take(40)) }
    fun ubahJenis(teks: String) = _uiState.update { it.copy(jenis = teks.take(30)) }
    fun ubahPetak(teks: String) = _uiState.update { it.copy(petak = teks.take(60)) }
    fun ubahTanggal(teks: String) = _uiState.update { it.copy(tanggalTanam = teks.take(10)) }
    fun ubahPenanggungJawab(teks: String) = _uiState.update { it.copy(penanggungJawab = teks.take(40)) }

    // Foto bersifat opsional: kalau izin ditolak, tanaman tetap bisa disimpan tanpa foto
    fun terimaFoto(hasil: HasilFoto) = _uiState.update {
        when (hasil) {
            is HasilFoto.Berhasil -> it.copy(fotoBukti = hasil.data, pesanFoto = null, izinDitolakPermanen = false)
            HasilFoto.Batal -> it
            is HasilFoto.Ditolak -> it.copy(
                pesanFoto = if (hasil.permanen)
                    "Izin kamera ditolak. Aktifkan lewat Pengaturan kalau ingin melampirkan foto."
                else
                    "Kamera dipakai untuk foto bukti kondisi tanaman. Tanaman tetap bisa disimpan tanpa foto.",
                izinDitolakPermanen = hasil.permanen
            )
        }
    }

    fun hapusFoto() = _uiState.update { it.copy(fotoBukti = null) }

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
                draf.hapusDraf() // sudah terkirim, draf tidak diperlukan lagi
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
