package pw.binom.db.ksqlite.pool

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import platform.posix.getenv

/**
 * Каталог для временных файлов теста на Windows — СО СЛЭШЕМ НА КОНЦЕ.
 *
 * На mingwX64 `/tmp` не существует вовсе — SQLite падал с code 14
 * «unable to open database file». Берём TEMP/TMP из окружения процесса.
 *
 * ⚠️ Почему именно с `\` и именно с разделителем на конце: `Path(base, part)`
 * из kotlinx-io вставляет `SystemPathSeparator`, а на native он всегда `/`
 * (UnixPathSeparator) — даже на mingw. Путь вида `C:/.../Temp/ksqlite_test.db`
 * CRT-шный `remove()` не принимает («Invalid argument»). Поэтому склеиваем
 * строкой: `testTempDir + name` → `C:\...\Temp\ksqlite_test.db`.
 */
actual val testTempDir: String
    @OptIn(ExperimentalForeignApi::class)
    get() {
        val raw = getenv("TEMP")?.toKString()
            ?: getenv("TMP")?.toKString()
            ?: "C:\\Windows\\Temp"
        return if (raw.endsWith('\\') || raw.endsWith('/')) raw else "$raw\\"
    }
