package pw.binom.db.ksqlite.pool

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import platform.posix.getenv

actual val testTempDir: String
    @OptIn(ExperimentalForeignApi::class)
    get() = getenv("TEMP")?.toKString()
        ?: getenv("TMP")?.toKString()
        ?: "C:\Windows\Temp"
