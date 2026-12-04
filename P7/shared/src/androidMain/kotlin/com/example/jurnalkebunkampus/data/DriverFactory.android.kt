package com.example.jurnalkebunkampus.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.jurnalkebunkampus.db.KebunDb

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(KebunDb.Schema, context, "kebun.db")
}
