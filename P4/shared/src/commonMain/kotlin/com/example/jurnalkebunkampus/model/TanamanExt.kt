package com.example.jurnalkebunkampus.model

fun StatusTanaman.label(): String = when (this) {
    StatusTanaman.Disemai -> "Baru disemai, menunggu tunas"
    is StatusTanaman.Tumbuh -> "Sedang tumbuh, tinggi $tinggiCm cm"
    is StatusTanaman.Dipanen -> "Sudah dipanen: $hasilKg kg"
}

fun Tanaman.ringkas(): String = "#$id $nama, $petak"

fun Tanaman.teksFoto(): String = fotoUrl ?: "Belum ada foto"