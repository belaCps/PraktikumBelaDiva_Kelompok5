package com.example.jurnalkebunkampus.ai

import kotlinx.serialization.Serializable

// Jawaban AI setelah di-parse. Field alasan tidak wajib.
@Serializable
data class SaranTanaman(
    val nama: String,
    val jenis: String,
    val kebun: String,
    val alasan: String = ""
)
