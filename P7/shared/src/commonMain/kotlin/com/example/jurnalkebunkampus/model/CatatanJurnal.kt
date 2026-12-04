package com.example.jurnalkebunkampus.model

data class CatatanJurnal(
    val id: Int,
    val tanamanId: Int,
    val tanggal: String,
    val aktivitas: String,
    val isi: String,
    val penulis: String,
    val fotoUrl: String?
)

