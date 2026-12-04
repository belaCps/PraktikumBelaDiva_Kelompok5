package com.example.jurnalkebunkampus.nav

import kotlinx.serialization.Serializable

// Lima rute bertipe. Rute tanpa data cukup object, rute yang membawa data memakai data class.

// Tiga tab utama di menu bawah
@Serializable object RuteBeranda
@Serializable object RuteAsisten
@Serializable object RuteProfil

// Layar turunan dari Beranda
@Serializable data class RuteDetail(val id: Int)   // hanya membawa id tanaman
@Serializable object RuteForm
