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
 *
 * ⚠️ Обратные слэши заменяем на прямые: kotlinx-io.файловые Path склеивают
 * сегменты через `/`, и `C:\...\Temp` + `/файл` даёт смешанный путь, на
 * котором Win32 DeleteFile отвечает «Invalid argument» (проверено на живом
 * раннере). С прямыми слэшами путь однородный и Windows его принимает.
 */
actual val testTempDir: String
    @OptIn(ExperimentalForeignApi::class)
    get() = (getenv("TEMP")?.toKString()
        ?: getenv("TMP")?.toKString()
        ?: "C:/Windows/Temp").replace('\\', '/')
