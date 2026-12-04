# P6 - Networking REST API dengan Ktor

Data tanaman JurnalKebunKampus sekarang diambil dari server lewat Ktor, melalui repository (`Sumber`), dengan tiga keadaan layar: Memuat, Berhasil, dan Gagal (dengan tombol Coba lagi).

## Alamat API

Mock API buatan kelompok: file JSON di folder `api/` pada repository ini, dibaca lewat raw GitHub.

```
BASE_URL  = https://raw.githubusercontent.com/belaCps/PraktikumBelaDiva_Kelompok5/main/api
URL_KIRIM = https://jsonplaceholder.typicode.com/posts
```

| Method | Endpoint | Artinya |
|---|---|---|
| GET | `BASE_URL/tanaman.json` | Ambil semua tanaman |
| GET | `BASE_URL/tanaman/{id}.json` | Ambil satu tanaman (dipakai layar detail, id yang tidak ada dijawab 404) |
| POST | `URL_KIRIM` | Kirim tanaman baru, server membalas 201 Created dengan id baru |

Catatan: file statis di GitHub tidak bisa menerima POST, jadi pengiriman memakai JSONPlaceholder yang hanya memalsukan penyimpanan. Tanaman yang berhasil dikirim juga disimpan di memori oleh `SumberTanamanJaringan` supaya tetap tampil.

## Checkpoint minggu 6

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Data dari server: mock API dipanggil dengan Ktor | `data/Jaringan.kt` (HttpClient, ContentNegotiation, HttpTimeout, expectSuccess), `data/TanamanApi.kt` (GET dan POST), `data/TanamanDto.kt` (`@Serializable`) |
| 2 | Lewat repository: implementasi Sumber untuk entitas utama, layar tetap memakai ViewModel | `data/Sumber.kt` (tambah `semua()` dan `kirim()`), `data/SumberTanamanJaringan.kt`, `data/Penyedia.kt`, `ui/DaftarTanamanViewModel.kt`, `ui/DetailTanamanViewModel.kt`, `ui/FormTanamanViewModel.kt` |
| 3 | Memuat dan error: tiga keadaan tampil, error punya pesan jelas dan tombol coba lagi | `ui/DaftarUiState.kt` (sealed interface), `ui/DaftarTanamanScreen.kt` (when), `ui/PesanGagal.kt`, `data/Pesan.kt` (`pesanUntuk`) |

## Alur data

```
Server (api/tanaman.json) -> TanamanApi (Ktor) -> TanamanDto -> keTanaman() -> SumberTanamanJaringan
    -> DaftarTanamanViewModel (DaftarUiState) -> DaftarTanamanScreen -> LayarUtama
```

- Engine Ktor: OkHttp di Android, CIO di desktop. Android butuh izin `INTERNET` di `AndroidManifest.xml`.
- Layar tidak pernah melihat `TanamanDto`. Kalau nama kunci JSON berubah, cukup `keTanaman()` yang diubah.
- Kunci tambahan dari server (misalnya `dibuatPada`) dilewati karena `ignoreUnknownKeys = true`.
- Form: kalau kirim gagal, isi form tidak dikosongkan dan pesan error muncul di bawah kolom.
- Mau balik ke data palsu? Ganti satu baris di `data/Penyedia.kt` menjadi `SumberTanamanPalsu()`.

## Tangkapan layar

| Memuat | Berhasil | Gagal (internet mati) |
|---|---|---|
| ![Memuat](p6-memuat.png) | ![Berhasil](p6-berhasil.png) | ![Gagal](p6-gagal.png) |
