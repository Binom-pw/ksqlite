package pw.binom.db.ksqlite.pool

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import platform.posix.getenv

/**
 * Каталог для временных файлов теста на Windows.
 *
 * На mingwX64 `/tmp` не существует вовсе — SQLite падал с code 14
 * «unable to open database file». Берём TEMP/TMP из окружения процесса;
 * если и их нет (служба без профиля), падаем на системный каталог.
 * Прямой слэш Windows принимает наравне с обратным.
 */
actual val testTempDir: String
    @OptIn(ExperimentalForeignApi::class)
    get() = getenv("TEMP")?.toKString()
        ?: getenv("TMP")?.toKString()
        ?: "C:/Windows/Temp"
