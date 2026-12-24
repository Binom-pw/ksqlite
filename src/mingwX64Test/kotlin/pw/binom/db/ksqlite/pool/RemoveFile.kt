package pw.binom.db.ksqlite.pool

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.wideChar
import platform.posix.remove
import platform.windows.DeleteFileW
import platform.windows.MultiByteToWideChar
import platform.windows.CP_UTF8

/**
 * Удаление файла для mingw (Windows).
 *
 * Тот же `expect fun removeFile` из `commonTest`.
 *
 * ⚠️ Почему не просто `remove(path)`: `platform.posix.remove` в mingw
 * компилируется и даже не падает, но файл на диске ОСТАЁТСЯ. Проверено на
 * живом раннере: после прогона `ksqlite_test_0_0.db` (+ -wal/-shm) лежат
 * в %TEMP%, и следующий запуск падает «table t already exists» — 8 из 20.
 *
 * Поэтому зовём Win32 `DeleteFileW` напрямую (UTF-16).
 */
@OptIn(ExperimentalForeignApi::class)
actual fun removeFile(path: String) {
    remove(path)
    deleteFileWide(path)
}

/** Путь в UTF-16 → Win32 DeleteFileW. Файла нет — тихо выходим. */
@OptIn(ExperimentalForeignApi::class)
private fun deleteFileWide(path: String) {
    memScoped {
        val needed = MultiByteToWideChar(CP_UTF8, 0, path, -1, null, 0)
        if (needed <= 0) return
        val buf = allocArray<wideChar>(needed * 2)
        MultiByteToWideChar(CP_UTF8, 0, path, -1, buf, needed)
        DeleteFileW(buf)
    }
}
