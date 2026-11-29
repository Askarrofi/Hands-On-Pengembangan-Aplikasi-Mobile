package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DatabaseDriverFactory actual constructor(
    preferensiQueries: Any,
    preferensiQueries: Any
) {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(AppDatabase.Schema, "catatan.db")
    }
}
