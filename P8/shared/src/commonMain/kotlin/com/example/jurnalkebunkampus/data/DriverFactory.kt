package com.example.jurnalkebunkampus.data

import app.cash.sqldelight.db.SqlDriver

// Tiap platform punya cara sendiri membuka SQLite.
expect class DriverFactory {
    fun createDriver(): SqlDriver
}
