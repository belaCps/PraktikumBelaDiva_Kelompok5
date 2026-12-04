# P3 - Dasar Compose Multiplatform

Layar daftar tanaman JurnalKebunKampus (Android dan desktop, satu kode).

## Checkpoint minggu 3

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Layar daftar: LazyColumn berisi kartu entitas utama dan label status dari sealed class | `ui/DaftarTanaman.kt`, `ui/KartuTanaman.kt`, `ui/LabelStatus.kt` (12 data contoh di `data/DataContoh.kt`) |
| 2 | Olah sebelum tampil: minimal satu filter atau urutan | `sortedByDescending { it.tanggalTanam }` (terbaru di atas) dan `count { it.status is StatusTanaman.Dipanen }` di `ui/LayarUtama.kt` |
| 3 | Satu aksi utama: FAB tambah data (belum berfungsi) | `FloatingActionButton` di `ui/LayarUtama.kt` |

## Struktur file baru

- `data/DataContoh.kt`: daftar 12 `Tanaman`
- `ui/Warna.kt`: palet warna
- `ui/LabelStatus.kt`: label pil, `when` pada `StatusTanaman`
- `ui/KartuTanaman.kt`: Card > Row > Column + label
- `ui/DaftarTanaman.kt`: LazyColumn dengan `key = { it.id }`
- `ui/LayarUtama.kt`: Scaffold, header, daftar, FAB
- `App.kt`: tema + `LayarUtama()`

## Tangkapan Layar (P3)

| Android | Desktop |
|---|---|
| ![Android P3](adro.png) | ![Desktop P3](dekstop.png) |

## Cara menjalankan

- Android: pilih konfigurasi `androidApp`, lalu Run
- Desktop: `./gradlew :desktopApp:run`
