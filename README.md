
# JurnalKebunKampus

Aplikasi jurnal kebun kampus untuk mencatat dan memantau tanaman di kebun kampus.

Dibangun dengan Kotlin Multiplatform dan Compose Multiplatform (Android dan Desktop).

**Tema:** (nomor tema) - JurnalKebunKampus  
**Kelompok:** 5

## Anggota

| Nama | NIM | Peran |
|---|---|---|
| Bela Citra Permata Sari | 124140051 | Ketua |
| Divania Rosanti Carfiogriffa Munthe | 124140027 | Anggota |

## Isi Repository

| Folder | Isi |
|---|---|
| P1 | Kerangka aplikasi KMP (Android + desktop) |
| P2 | Model data, coroutines, dan Flow |
| P3–P6 | Pengembangan aplikasi sesuai pertemuan |
| P7 | Penyimpanan lokal dan offline-first |

## Tangkapan Layar (P1)

| Android | Desktop |
|---|---|
| ![Android](androidp1.png) | ![Desktop](dekstopp1.png) |

## Tangkapan Layar (P2)

![Screenshot P2](p2.png)

---

# P7 - Penyimpanan Lokal dan Offline-first

JurnalKebunKampus sekarang menyimpan daftar tanaman dan draf form di perangkat dengan SQLDelight.

## Checkpoint minggu 7

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | SQLDelight terpasang | `sqldelight/.../db/Tanaman.sq` dan `Draf.sq`, `data/DriverFactory.kt` (expect) dengan actual untuk Android dan desktop (JVM) |
| 2 | Data terakhir saat offline | `data/SumberTanamanOffline.kt` (`pantauSemua`, `segarkan`), `ui/DaftarTanamanViewModel.kt`, `ui/PitaOffline.kt` |
| 3 | Draf tidak hilang | `ui/FormTanamanViewModel.kt` menyimpan otomatis ke tabel `Draf` dan memulihkannya saat form dibuka |

## Alur offline-first

```text
Server --(Ktor, segarkan)--> SQLDelight (kebun.db) --(Flow)--> ViewModel --> Layar
```

1. Layar hanya membaca database lewat `pantauSemua()`.
2. `segarkan()` mengambil data server dulu, baru mengganti isi tabel dalam satu `transaction`.
3. Kalau server tidak terjangkau, database tidak disentuh. Daftar terakhir tetap tampil dengan pesan kecil dan tombol **Coba lagi**.
4. Kalau database masih kosong dan offline, tampil layar Gagal.
5. Tanaman kiriman perangkat ini ditandai `lokal = 1` supaya tidak terhapus saat penyegaran.
6. Isi form disimpan 500 ms setelah berhenti mengetik, dan draf dihapus setelah kirim berhasil.

Mengirim tanaman baru tetap butuh internet. Saat offline, kirim gagal dan isian tetap ada sebagai draf.

## Tangkapan layar P7

| Daftar saat mode pesawat | Draf kembali setelah aplikasi dibuka ulang |
|---|---|
| ![Daftar mode pesawat](p7-offline.png) | ![Draf](p7-draf.png) |

## Cara Menjalankan

Buka folder pertemuan (misalnya `P1`) di Android Studio, lalu:

- Android: pilih konfigurasi `androidApp`, lalu Run.
- Desktop: `./gradlew :desktopApp:run` (database di folder `.jurnalkebunkampus` pada home pengguna).
