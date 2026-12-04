# P7 - Penyimpanan Lokal dan Offline-first

JurnalKebunKampus sekarang menyimpan daftar tanaman dan draf form di perangkat dengan SQLDelight.

## Checkpoint minggu 7

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | SQLDelight terpasang | `sqldelight/.../db/Tanaman.sq` dan `Draf.sq`, `data/DriverFactory.kt` (expect) dengan actual untuk Android dan desktop (JVM) |
| 2 | Data terakhir saat offline | `data/SumberTanamanOffline.kt` (`pantauSemua`, `segarkan`), `ui/DaftarTanamanViewModel.kt`, `ui/PitaOffline.kt` |
| 3 | Draf tidak hilang | `ui/FormTanamanViewModel.kt` menyimpan otomatis ke tabel `Draf` dan memulihkannya saat form dibuka |

## Alur offline-first

```
Server --(Ktor, segarkan)--> SQLDelight (kebun.db) --(Flow)--> ViewModel --> Layar
```

1. Layar hanya membaca database lewat `pantauSemua()`.
2. `segarkan()` mengambil data server dulu, baru mengganti isi tabel dalam satu `transaction`.
3. Kalau server tidak terjangkau, database tidak disentuh. Daftar terakhir tetap tampil dengan pesan kecil dan tombol **Coba lagi**.
4. Kalau database masih kosong dan offline, tampil layar Gagal.
5. Tanaman kiriman perangkat ini ditandai `lokal = 1` supaya tidak terhapus saat penyegaran.
6. Isi form disimpan 500 ms setelah berhenti mengetik, dan draf dihapus setelah kirim berhasil.

Mengirim tanaman baru tetap butuh internet. Saat offline, kirim gagal dan isian tetap ada sebagai draf.

## Tangkapan layar

| Daftar saat mode pesawat | Draf kembali setelah aplikasi dibuka ulang |
|---|---|
| ![Daftar mode pesawat](p7-offline.png) | ![Draf](p7-draf.png) |

## Cara menjalankan

- Android: pilih konfigurasi `androidApp`, lalu Run
- Desktop: `./gradlew :desktopApp:run` (database di folder `.jurnalkebunkampus` pada home pengguna)
