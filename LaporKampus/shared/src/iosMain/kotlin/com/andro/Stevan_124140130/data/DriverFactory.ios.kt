package com.andro.Stevan_124140130.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.andro.Stevan_124140130.db.LaporKampusDb

actual class DriverFactory {
    actual fun createDriver(): SqlDriver =
        NativeSqliteDriver(LaporKampusDb.Schema, "laporkampus.db")
}
