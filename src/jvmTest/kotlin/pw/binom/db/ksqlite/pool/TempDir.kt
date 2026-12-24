package pw.binom.db.ksqlite.pool

actual val testTempDir: String
    get() = (System.getProperty("java.io.tmpdir") ?: "/tmp").let {
        if (it.endsWith("/") || it.endsWith("\\")) it else "$it/"
    }
