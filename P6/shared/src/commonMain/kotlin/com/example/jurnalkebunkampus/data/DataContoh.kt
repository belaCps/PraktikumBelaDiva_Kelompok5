package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman

// Data contoh untuk layar daftar (minimal 10 data, memakai data class & sealed class minggu lalu)
val dataContohTanaman = listOf(
    Tanaman(1, "Cabai Rawit", "Sayuran", "Petak A3, Kebun Gedung F",
        "2026-11-20", "Bela", null),
    Tanaman(2, "Kangkung", "Sayuran", "Petak B1, Kebun Embung",
        "2026-11-25", "Divania", "https://contoh.itera.ac.id/foto/kangkung.jpg",
        StatusTanaman.Tumbuh(35)),
    Tanaman(3, "Bayam Hijau", "Sayuran", "Petak B2, Kebun Embung",
        "2026-11-10", "Divania", null, StatusTanaman.Dipanen(1.2)),
    Tanaman(4, "Tomat Cherry", "Buah", "Petak A1, Kebun Gedung F",
        "2026-10-28", "Bela", "https://contoh.itera.ac.id/foto/tomat.jpg",
        StatusTanaman.Tumbuh(60)),
    Tanaman(5, "Sawi Pakcoy", "Sayuran", "Petak C1, Kebun Embung",
        "2026-11-27", "Bela", null),
    Tanaman(6, "Terong Ungu", "Buah", "Petak A2, Kebun Gedung F",
        "2026-10-15", "Divania", null, StatusTanaman.Tumbuh(85)),
    Tanaman(7, "Kemangi", "Rempah", "Petak D1, Kebun Asrama",
        "2026-11-05", "Bela", "https://contoh.itera.ac.id/foto/kemangi.jpg",
        StatusTanaman.Dipanen(0.4)),
    Tanaman(8, "Selada Keriting", "Sayuran", "Petak C2, Kebun Embung",
        "2026-12-01", "Divania", null),
    Tanaman(9, "Pare", "Sayuran", "Petak D2, Kebun Asrama",
        "2026-10-20", "Bela", null, StatusTanaman.Tumbuh(120)),
    Tanaman(10, "Timun Suri", "Buah", "Petak A4, Kebun Gedung F",
        "2026-11-15", "Divania", "https://contoh.itera.ac.id/foto/timun.jpg",
        StatusTanaman.Tumbuh(40)),
    Tanaman(11, "Kacang Panjang", "Sayuran", "Petak D3, Kebun Asrama",
        "2026-11-02", "Bela", null, StatusTanaman.Dipanen(2.0)),
    Tanaman(12, "Daun Bawang", "Rempah", "Petak C3, Kebun Embung",
        "2026-11-30", "Divania", null)
)
