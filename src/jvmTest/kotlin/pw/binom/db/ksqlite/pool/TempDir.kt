package pw.binom.db.ksqlite.pool

actual val testTempDir: String
    get() = System.getProperty("java.io.tmpdir") ?: "/tmp"
