package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.model.Tanaman

// Satu tempat untuk membuat database dan sumber data yang dipakai seluruh aplikasi.
object Penyedia {
    private var dbTerpasang: KebunDb? = null

    // Dipanggil sekali oleh tiap platform sebelum App() tampil.
    fun pasang(factory: DriverFactory) {
        if (dbTerpasang == null) dbTerpasang = KebunDb(factory.createDriver())
    }

    val db: KebunDb
        get() = checkNotNull(dbTerpasang) { "Panggil Penyedia.pasang() dulu" }

    val tanaman: SumberOffline<Tanaman> by lazy { SumberTanamanOffline(db, TanamanApi(buatClient())) }
}
