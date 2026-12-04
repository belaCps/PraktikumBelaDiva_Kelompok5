package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.ai.AsistenGemini
import com.example.jurnalkebunkampus.ai.AsistenPalsu
import com.example.jurnalkebunkampus.ai.AsistenTanaman
import com.example.jurnalkebunkampus.ai.buatClientGemini
import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.model.Tanaman

// Satu tempat untuk membuat database dan sumber data yang dipakai seluruh aplikasi.
object Penyedia {
    private var dbTerpasang: KebunDb? = null
    private var kunciGemini: String = ""

    // Dipanggil sekali oleh tiap platform sebelum App() tampil.
    // Kunci Gemini dibaca platform dari local.properties (Android: BuildConfig,
    // desktop: variabel lingkungan), tidak pernah ditulis di kode.
    fun pasang(factory: DriverFactory, kunci: String = "") {
        if (dbTerpasang == null) dbTerpasang = KebunDb(factory.createDriver())
        kunciGemini = kunci
    }

    val db: KebunDb
        get() = checkNotNull(dbTerpasang) { "Panggil Penyedia.pasang() dulu" }

    val tanaman: SumberOffline<Tanaman> by lazy { SumberTanamanOffline(db, TanamanApi(buatClient())) }

    // Tanpa kunci, aplikasi tetap jalan memakai jawaban palsu
    val asisten: AsistenTanaman by lazy {
        if (kunciGemini.isBlank()) AsistenPalsu()
        else AsistenGemini(buatClientGemini(), kunciGemini)
    }

    val pakaiGemini: Boolean get() = kunciGemini.isNotBlank()
}
