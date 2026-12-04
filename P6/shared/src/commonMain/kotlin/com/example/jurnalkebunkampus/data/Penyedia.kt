package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.Tanaman

// Satu tempat untuk memilih sumber data yang dipakai seluruh aplikasi.
// Mau kembali ke data palsu (misalnya saat tidak ada internet)? Ganti baris di bawah menjadi:
//     val tanaman: Sumber<Tanaman> = SumberTanamanPalsu()
object Penyedia {
    val tanaman: Sumber<Tanaman> by lazy { SumberTanamanJaringan(TanamanApi(buatClient())) }
}
