package com.example.jurnalkebunkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.jurnalkebunkampus.db.KebunDb
import java.io.File
import java.util.Properties

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        // Disimpan sebagai berkas (bukan di memori) supaya data bertahan setelah aplikasi ditutup
        val folder = File(System.getProperty("user.home"), ".jurnalkebunkampus").apply { mkdirs() }
        val berkas = File(folder, "kebun.db")
        return JdbcSqliteDriver("jdbc:sqlite:${berkas.absolutePath}", Properties(), KebunDb.Schema)
    }
}
