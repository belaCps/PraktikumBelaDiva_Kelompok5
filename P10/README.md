# P10 - Testing, Dependency Injection, dan Debugging

JurnalKebunKampus sekarang memakai **Koin** untuk menyediakan dependency, dan punya **test otomatis** yang jalan tanpa internet, tanpa kunci API, dan tanpa emulator.

## Checkpoint minggu 10

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Koin terpasang | `di/Modul.kt`: `dataModule` (single) dan `uiModule` (viewModel). Setiap layar mengambil ViewModel lewat `koinViewModel()` |
| 2 | 10+ unit test dengan fake | 19 test di `commonTest` dan `jvmTest` memakai `SumberUji`, `AsistenPalsu`, `AsistenGagal`, dan SQLite di memori |
| 3 | 3 UI test | `jvmTest/.../UiTest.kt` dengan `runComposeUiTest` |

## Menjalankan test

```
./gradlew :shared:jvmTest
```

Target desktop proyek ini bernama `jvm`, jadi `jvmTest` di sini sama dengan `desktopTest` di slide. Laporannya ada di `shared/build/reports/tests/jvmTest/index.html`.

![desktop test lulus](p10-tests.png)

## Dependency injection

```kotlin
val dataModule = module {
    single<KebunDb> { Penyedia.db }
    single { get<KebunDb>().drafQueries }
    single<SumberOffline<Tanaman>> { Penyedia.tanaman }
    single<Sumber<Tanaman>> { get<SumberOffline<Tanaman>>() }
    single<AsistenTanaman> { Penyedia.asisten }
}
val uiModule = module {
    viewModel { DaftarTanamanViewModel(get()) }
    viewModel { (id: Int) -> DetailTanamanViewModel(id, get()) }
    viewModel { FormTanamanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get(), get()) }
}
```

- `mulaiKoin()` dipanggil di `MainActivity` dan `main.kt` setelah `Penyedia.pasang()`.
- ViewModel sekarang menerima dependency lewat konstruktor dan tidak lagi mengambil `Penyedia` sendiri.
- Karena itu di test, ViewModel bisa langsung dibuat dengan fake.

## Daftar test

**Unit test (commonTest)**
- `FormTanamanUiStateTest`: semua terisi bisa simpan, nama hanya spasi ditolak, format tanggal salah ditolak, tidak bisa simpan saat sedang menyimpan
- `AsistenTest`: prompt memuat daftar jenis dan kebun dengan deskripsi di akhir, skema memakai daftar yang sama, `AsistenGagal` mengembalikan failure

**Unit test ViewModel (jvmTest)**, memakai `runTest`, `Dispatchers.setMain`, dan `advanceUntilIdle`
- Form: simpan berhasil (terkirim satu, draf terhapus), simpan gagal (pesan muncul, isian tetap), izin kamera ditolak permanen (tombol Pengaturan)
- Asisten: awal Kosong, AsistenPalsu menghasilkan Saran, AsistenGagal menghasilkan Gagal tanpa crash, Pakai mengisi draf dan tidak menyimpan tanaman
- Detail: id yang tidak ada menghasilkan Gagal
- Daftar: database kosong dan server mati menghasilkan Gagal, ada data lokal dan server mati tetap tampil dengan pita pesan

**Koin (jvmTest)**: `KoinModuleTest` mengganti `dataModule` dengan modul uji, merakit semua ViewModel, lalu `stopKoin()` di `@AfterTest`.

**UI test (jvmTest)**
1. Tombol Simpan nonaktif lalu aktif setelah kelima kolom diisi
2. Minta saran memunculkan kartu **Saran AI** dengan tombol Pakai dan Abaikan
3. AI gagal memunculkan pesan dan tombol Coba lagi, dan kolom deskripsi tetap aktif

## Debugging

- Stack trace: baca bagian `Caused by`, lalu cari baris pertama yang berasal dari paket `com.example.jurnalkebunkampus`.
- Logcat: filter `package:mine level:ERROR` atau `is:crash`. Log asisten memakai awalan yang sama, jadi bisa dicari dengan `message:[Asisten]`.

## Cara menjalankan aplikasi

- Android: Run `androidApp`
- Desktop: `./gradlew :desktopApp:run`
