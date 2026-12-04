package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.db.TanamanEntity
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman

// Baris database -> model aplikasi. Layar tidak pernah melihat TanamanEntity.
fun TanamanEntity.keTanaman() = Tanaman(
    id = id.toInt(),
    nama = nama,
    jenis = jenis,
    petak = petak,
    tanggalTanam = tanggalTanam,
    penanggungJawab = penanggungJawab,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Tumbuh" -> StatusTanaman.Tumbuh(tinggiCm?.toInt() ?: 0)
        "Dipanen" -> StatusTanaman.Dipanen(hasilKg ?: 0.0)
        else -> StatusTanaman.Disemai
    }
)
