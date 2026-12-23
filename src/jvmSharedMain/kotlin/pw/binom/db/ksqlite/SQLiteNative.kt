@file:OptIn(ExperimentalStdlibApi::class)

package pw.binom.db.ksqlite

/**
 * JNI entry points for SQLite — every method here has a matching
 * Java_pw_binom_db_ksqlite_SQLiteNative_* implementation in
 * src/jvmMain/c/ksqlite_jni.c. Handles are raw sqlite3* / sqlite3_stmt*
 * pointers, opaque to the JVM side. Each call is one round-trip into
 * native code; the JNI layer is intentionally a thin pass-through with
 * no extra object lifetime tracking.
 *
 * Integer constants like the SQLITE_* flags and error codes are exposed
 * as static methods so the JVM callers can compose them without seeing
 * the SQLite header directly.
 */
internal object SQLiteNative {

    fun load() = loadNativeLibrary()

    @JvmStatic @Suppress("NoAlloc") external fun open(path: String, flags: Int): Long
    @JvmStatic @Suppress("NoAlloc") external fun close(handle: Long): Int

    @JvmStatic @Suppress("NoAlloc") external fun exec(handle: Long, sql: String, changesOut: IntArray?): Int

    @JvmStatic @Suppress("NoAlloc") external fun prepare(handle: Long, sql: String, stmtOut: LongArray?): Int
    @JvmStatic @Suppress("NoAlloc") external fun step(stmt: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun reset(stmt: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun finalize(stmt: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun clearBindings(stmt: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun busyTimeout(handle: Long, ms: Int): Int

    @JvmStatic @Suppress("NoAlloc") external fun lastInsertRowId(handle: Long): Long
    @JvmStatic @Suppress("NoAlloc") external fun changes(handle: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun totalChanges(handle: Long): Int

    @JvmStatic @Suppress("NoAlloc") external fun bindNull(stmt: Long, idx: Int): Int
    @JvmStatic @Suppress("NoAlloc") external fun bindLong(stmt: Long, idx: Int, value: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun bindDouble(stmt: Long, idx: Int, value: Double): Int
    @JvmStatic @Suppress("NoAlloc") external fun bindText(stmt: Long, idx: Int, value: String): Int
    @JvmStatic @Suppress("NoAlloc") external fun bindBlob(stmt: Long, idx: Int, value: ByteArray?): Int

    @JvmStatic @Suppress("NoAlloc") external fun columnCount(stmt: Long): Int
    @JvmStatic @Suppress("NoAlloc") external fun columnName(stmt: Long, idx: Int): String?
    @JvmStatic @Suppress("NoAlloc") external fun columnType(stmt: Long, idx: Int): Int
    @JvmStatic @Suppress("NoAlloc") external fun getLong(stmt: Long, idx: Int): Long
    @JvmStatic @Suppress("NoAlloc") external fun getDouble(stmt: Long, idx: Int): Double
    @JvmStatic @Suppress("NoAlloc") external fun getText(stmt: Long, idx: Int): String?
    @JvmStatic @Suppress("NoAlloc") external fun getBytes(stmt: Long, idx: Int): ByteArray?
    @JvmStatic @Suppress("NoAlloc") external fun errmsg(handle: Long, out: ByteArray, maxLen: Int): Int

    @JvmStatic @Suppress("NoAlloc") external fun flagOpenReadWrite(): Int
    @JvmStatic @Suppress("NoAlloc") external fun flagOpenCreate(): Int
    @JvmStatic @Suppress("NoAlloc") external fun flagOpenReadOnly(): Int
    @JvmStatic @Suppress("NoAlloc") external fun flagOpenMemory(): Int

    @JvmStatic @Suppress("NoAlloc") external fun sqliteOk(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteRow(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteDone(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteInteger(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteFloat(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteText(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteBlob(): Int
    @JvmStatic @Suppress("NoAlloc") external fun sqliteNull(): Int
}