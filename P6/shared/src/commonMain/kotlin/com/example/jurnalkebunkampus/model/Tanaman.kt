package com.example.jurnalkebunkampus.model

data class Tanaman(
    val id: Int,
    val nama: String,
    val jenis: String,
    val petak: String,
    val tanggalTanam: String,
    val penanggungJawab: String,
    val fotoUrl: String?,
    val status: StatusTanaman = StatusTanaman.Disemai
)

