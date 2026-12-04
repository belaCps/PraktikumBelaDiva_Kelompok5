package com.example.jurnalkebunkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import org.jetbrains.skia.Image
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

// Desktop tidak punya kamera bawaan yang seragam dan tidak ada dialog izin,
// jadi foto bukti dipilih dari berkas lewat FileDialog.
@Composable
actual fun rememberAmbilFoto(hasil: (HasilFoto) -> Unit): () -> Unit {
    val kirimHasil by rememberUpdatedState(hasil)
    return remember {
        {
            val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD).apply {
                setFilenameFilter { _, nama ->
                    nama.lowercase().run { endsWith(".jpg") || endsWith(".jpeg") || endsWith(".png") }
                }
                isVisible = true // menunggu sampai pengguna memilih atau menutup
            }
            val berkas = dialog.file?.let { File(dialog.directory, it) }
            kirimHasil(if (berkas == null) HasilFoto.Batal else HasilFoto.Berhasil(berkas.readBytes()))
        }
    }
}

@Composable
actual fun rememberBukaPengaturan(): () -> Unit = remember { {} }

actual fun ByteArray.keGambar(): ImageBitmap? =
    runCatching { Image.makeFromEncoded(this).toComposeImageBitmap() }.getOrNull()
