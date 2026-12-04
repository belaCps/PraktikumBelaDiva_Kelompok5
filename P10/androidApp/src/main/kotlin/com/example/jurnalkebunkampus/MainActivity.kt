package com.example.jurnalkebunkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jurnalkebunkampus.data.DriverFactory
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.di.mulaiKoin
import com.example.jurnalkebunkampus.data.dataContohTanaman
import com.example.jurnalkebunkampus.ui.LayarUtama

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Kunci Gemini datang dari BuildConfig (diisi dari local.properties saat build)
        Penyedia.pasang(DriverFactory(applicationContext), BuildConfig.GEMINI_API_KEY)
        mulaiKoin() // P10: dependency disediakan Koin

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    // Preview tidak punya database, jadi memakai data contoh
    LayarUtama(dataContohTanaman, bukaDetail = {}, bukaForm = {})
}
