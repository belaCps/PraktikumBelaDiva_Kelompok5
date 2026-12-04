package com.example.jurnalkebunkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap

// Hasil dari mencoba mengambil foto. Ditulis di commonMain supaya form
// bisa menangani semua kemungkinan tanpa tahu platformnya apa.
sealed interface HasilFoto {
    // Foto berhasil diambil, isinya JPEG/PNG dalam bentuk ByteArray (ada di semua platform)
    class Berhasil(val data: ByteArray) : HasilFoto
    // Pengguna menutup kamera atau dialog tanpa memilih foto
    data object Batal : HasilFoto
    // Izin kamera ditolak. permanen = true kalau dialog izin tidak akan muncul lagi
    data class Ditolak(val permanen: Boolean) : HasilFoto
}

// Mengembalikan fungsi yang dipanggil tombol "Ambil foto bukti".
// Android: minta izin CAMERA lalu buka kamera. Desktop: pilih berkas foto.
// Pakai expect karena launcher Android harus dibuat di dalam composable.
@Composable
expect fun rememberAmbilFoto(hasil: (HasilFoto) -> Unit): () -> Unit

// Membuka halaman pengaturan aplikasi (dipakai saat izin ditolak permanen).
// Desktop tidak punya izin kamera, jadi fungsinya tidak melakukan apa-apa.
@Composable
expect fun rememberBukaPengaturan(): () -> Unit

// Mengubah ByteArray foto menjadi gambar untuk ditampilkan di Compose
expect fun ByteArray.keGambar(): ImageBitmap?
