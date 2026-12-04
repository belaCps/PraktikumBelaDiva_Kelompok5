# P4 - State dan MVVM

Form tambah tanaman JurnalKebunKampus dengan ViewModel dan StateFlow. Tanaman baru langsung muncul di layar daftar.

## Checkpoint minggu 4

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Form tambah: layar form entitas utama, memakai KolomTeks tanpa state | `ui/FormTanamanScreen.kt`, `ui/KolomTeks.kt` |
| 2 | ViewModel: UiState dan ViewModel dengan StateFlow, simpan hanya bila valid | `ui/FormTanamanUiState.kt` (`bisaSimpan`), `ui/FormTanamanViewModel.kt` |
| 3 | Daftar ikut bertambah: data baru masuk sumber palsu dan tampil di layar daftar | `data/SumberDaftarTanaman.kt` (MutableStateFlow), `ui/DaftarTanamanViewModel.kt`, `App.kt` |

## Alur MVVM

- View: `FormTanamanScreen` dan `LayarUtama` hanya membaca state dan meneruskan aksi.
- ViewModel: `FormTanamanViewModel` menyimpan `uiState`, memvalidasi, dan menyimpan ke sumber palsu.
- Model: `Tanaman`, `StatusTanaman`, dan `SumberDaftarTanaman`.

## Tangkapan layar

![Android P3](androp4.png)

## Cara menjalankan

- Android: pilih konfigurasi `androidApp`, lalu Run
- Desktop: `./gradlew :desktopApp:run`
