package com.example.jurnalkebunkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jurnalkebunkampus.data.DriverFactory
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.data.dataContohTanaman
import com.example.jurnalkebunkampus.ui.LayarUtama

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        Penyedia.pasang(DriverFactory(applicationContext))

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
