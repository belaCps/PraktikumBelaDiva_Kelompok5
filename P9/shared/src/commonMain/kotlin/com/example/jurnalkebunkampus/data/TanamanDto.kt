package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.serialization.Serializable

// Bentuk data persis seperti JSON dari server. Nama properti = nama kunci JSON.
@Serializable
data class TanamanDto(
    val id: Int,
    val nama: String,
    val jenis: String,
    val petak: String,
    val tanggalTanam: String,
    val penanggungJawab: String,
    val status: String,
    val fotoUrl: String? = null,   // = null: kunci ini boleh tidak dikirim
    val tinggiCm: Int? = null,
    val hasilKg: Double? = null
)

// Yang dikirim saat POST: tanpa id, karena id dibuat server
@Serializable
data class TanamanBaruDto(
    val nama: String,
    val jenis: String,
    val petak: String,
    val tanggalTanam: String,
    val penanggungJawab: String,
    val status: String // tanpa nilai bawaan, supaya selalu ikut terkirim dalam JSON
)

// Layar tidak pernah melihat DTO. Kalau server ganti nama kunci, cukup fungsi ini yang diubah.
fun TanamanDto.keTanaman() = Tanaman(
    id = id,
    nama = nama,
    jenis = jenis,
    petak = petak,
    tanggalTanam = tanggalTanam,
    penanggungJawab = penanggungJawab,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Tumbuh" -> StatusTanaman.Tumbuh(tinggiCm ?: 0)
        "Dipanen" -> StatusTanaman.Dipanen(hasilKg ?: 0.0)
        else -> StatusTanaman.Disemai
    }
)

fun Tanaman.keTanamanBaruDto() = TanamanBaruDto(
    nama = nama,
    jenis = jenis,
    petak = petak,
    tanggalTanam = tanggalTanam,
    penanggungJawab = penanggungJawab,
    status = "Disemai"
)
