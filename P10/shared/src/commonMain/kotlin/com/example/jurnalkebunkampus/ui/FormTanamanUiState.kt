package com.example.jurnalkebunkampus.ui

// Satu data class untuk seluruh layar form
data class FormTanamanUiState(
    val nama: String = "",
    val jenis: String = "",
    val petak: String = "",
    val tanggalTanam: String = "",
    val penanggungJawab: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null, // pesan kalau gagal mengirim ke server
    val idTersimpan: Int? = null, // terisi setelah berhasil disimpan, dipakai untuk membuka detailnya
    val fotoBukti: ByteArray? = null, // foto bukti dari kamera (Android) atau berkas (desktop), opsional
    val pesanFoto: String? = null, // penjelasan kalau izin kamera ditolak
    val izinDitolakPermanen: Boolean = false // tampilkan tombol Buka Pengaturan
) {
    // Format tanggal harus yyyy-MM-dd supaya urutan di layar daftar tetap benar
    val tanggalValid: Boolean
        get() = Regex("""\d{4}-\d{2}-\d{2}""").matches(tanggalTanam)

    // Dihitung dari nilai lain, tidak disimpan sendiri
    val bisaSimpan: Boolean
        get() = nama.isNotBlank() &&
                jenis.isNotBlank() &&
                petak.isNotBlank() &&
                penanggungJawab.isNotBlank() &&
                tanggalValid &&
                !sedangMenyimpan
}
