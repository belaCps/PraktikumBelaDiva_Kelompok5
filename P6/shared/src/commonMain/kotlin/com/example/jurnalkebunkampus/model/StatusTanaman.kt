package com.example.jurnalkebunkampus.model

sealed class StatusTanaman {
    data object Disemai : StatusTanaman()
    data class Tumbuh(val tinggiCm: Int) : StatusTanaman()
    data class Dipanen(val hasilKg: Double) : StatusTanaman()
}