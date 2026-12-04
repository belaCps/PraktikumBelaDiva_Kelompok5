# P8 - Fitur Khusus Platform

JurnalKebunKampus sekarang bisa melampirkan **foto bukti** kondisi tanaman di form tanaman baru. Di Android foto diambil dari kamera, sedangkan di desktop dipilih dari berkas.

## Checkpoint minggu 8

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Fitur platform tema | Kamera lewat `expect fun rememberAmbilFoto(...)` di `platform/AmbilFoto.kt` (commonMain) |
| 2 | Dua platform | `actual` di `androidMain` (kamera + izin) dan `jvmMain` (FileDialog untuk desktop) |
| 3 | Izin ditangani | Izin `CAMERA` diminta saat tombol ditekan; kalau ditolak, form tetap bisa disimpan tanpa foto |

## Kenapa expect/actual

Launcher izin dan kamera di Android harus dibuat di dalam composable (`rememberLauncherForActivityResult`), jadi `expect fun` lebih cocok daripada interface. Hasilnya berupa `ByteArray`, tipe yang ada di semua platform, sehingga ViewModel di commonMain tidak perlu tahu soal `Bitmap` atau `File`.

```
commonMain   expect fun rememberAmbilFoto(hasil: (HasilFoto) -> Unit): () -> Unit
androidMain  RequestPermission -> TakePicturePreview -> Bitmap dikompres ke JPEG
jvmMain      FileDialog -> berkas .jpg/.png dibaca jadi ByteArray
```

`HasilFoto` punya tiga kemungkinan: `Berhasil(data)`, `Batal`, dan `Ditolak(permanen)`.

## Alur izin kamera (Android)

1. Izin tidak diminta saat aplikasi dibuka, tetapi saat tombol **Ambil foto bukti** ditekan.
2. Kalau izin sudah ada, kamera langsung terbuka.
3. Kalau ditolak sekali, muncul penjelasan bahwa kamera dipakai untuk foto bukti, dan tanaman tetap bisa disimpan tanpa foto.
4. Kalau ditolak permanen (`shouldShowRequestPermissionRationale` bernilai false), muncul tombol **Buka Pengaturan** yang membuka `Settings.ACTION_APPLICATION_DETAILS_SETTINGS`.
5. Izin dideklarasikan di `androidApp/src/main/AndroidManifest.xml`, lengkap dengan `uses-feature` kamera `required="false"`.

Di desktop tidak ada dialog izin, jadi jalurnya hanya pilih berkas atau batal.

## Berkas yang berubah

- `shared/src/commonMain/.../platform/AmbilFoto.kt` (baru): `HasilFoto`, `expect rememberAmbilFoto`, `rememberBukaPengaturan`, dan `keGambar`
- `shared/src/androidMain/.../platform/AmbilFoto.android.kt` (baru)
- `shared/src/jvmMain/.../platform/AmbilFoto.jvm.kt` (baru)
- `ui/FormTanamanUiState.kt`: `fotoBukti`, `pesanFoto`, dan `izinDitolakPermanen`
- `ui/FormTanamanViewModel.kt`: `terimaFoto()` dan `hapusFoto()`
- `ui/FormTanamanScreen.kt`: bagian Foto bukti
- `shared/build.gradle.kts`: `activity-compose` di androidMain
- `AndroidManifest.xml`: izin `CAMERA`

Catatan: foto baru disimpan di layar form. API GitHub raw belum menerima unggahan berkas, jadi foto belum ikut terkirim ke server.

## Klip

| Izin diberikan | Izin ditolak |
|---|---|
| ![Izin diberikan](p8-izin-diberikan.gif) | ![Izin ditolak](p8-izin-ditolak.gif) |

Untuk menguji ulang dialog izin, hapus data aplikasi atau uninstall lalu pasang lagi.

## Cara menjalankan

- Android: pilih konfigurasi `androidApp`, lalu Run
- Desktop: `./gradlew :desktopApp:run`
