package com.example.jurnalkebunkampus.platform

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (HasilFoto) -> Unit): () -> Unit {
    val context = LocalContext.current
    val kirimHasil by rememberUpdatedState(hasil)

    // 1. Kamera: mengembalikan Bitmap kecil (preview), cukup untuk foto bukti
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        kirimHasil(if (bitmap == null) HasilFoto.Batal else HasilFoto.Berhasil(bitmap.keJpeg()))
    }

    // 2. Izin: hasilnya Boolean (diizinkan atau tidak)
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        if (boleh) {
            kamera.launch(null)
        } else {
            // Kalau sistem tidak mau menampilkan penjelasan lagi, berarti ditolak permanen
            val activity = context.cariActivity()
            val masihBisaTanya = activity != null &&
                ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.CAMERA)
            kirimHasil(HasilFoto.Ditolak(permanen = !masihBisaTanya))
        }
    }

    return remember(context) {
        {
            val sudahBoleh = ContextCompat.checkSelfPermission(
                context, Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
            // Izin hanya diminta saat tombol ditekan, bukan saat aplikasi dibuka
            if (sudahBoleh) kamera.launch(null) else izin.launch(Manifest.permission.CAMERA)
        }
    }
}

@Composable
actual fun rememberBukaPengaturan(): () -> Unit {
    val context = LocalContext.current
    return remember(context) {
        {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }
}

actual fun ByteArray.keGambar(): ImageBitmap? =
    BitmapFactory.decodeByteArray(this, 0, size)?.asImageBitmap()

// Bitmap hanya ada di Android, jadi dikompres ke JPEG supaya jadi ByteArray
private fun Bitmap.keJpeg(): ByteArray {
    val keluaran = ByteArrayOutputStream()
    compress(Bitmap.CompressFormat.JPEG, 85, keluaran)
    return keluaran.toByteArray()
}

// LocalContext bisa berupa ContextWrapper, jadi dicari Activity aslinya
private fun Context.cariActivity(): Activity? {
    var c: Context? = this
    while (c is ContextWrapper) {
        if (c is Activity) return c
        c = c.baseContext
    }
    return null
}
