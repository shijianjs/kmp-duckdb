package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBBitValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBDateValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBDecimalValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBIntervalValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBMapValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimeTZValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimeValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampMillisecondsValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampNanosecondsValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampSecondsValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampTZValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampTZNanosecondsValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBUnionValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBUUIDValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBValue
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBVariantValue
import io.github.shijianjs.ktjs.duckdb.node.values.JsBigInt
import js.typedarrays.Uint8Array
import kotlin.js.JsAny

/**
 * Upstream `class DuckDBAppender`: bulk-appends rows to a table, column by column.
 *
 * Create one with [DuckDBConnection.createAppender]. Call one `append*` per column, then [endRow];
 * [flushSync] writes the buffered rows to the table.
 */
external interface DuckDBAppender {
    /** The connection the appender belongs to. */
    val connection: DuckDBConnection

    /** The number of columns the target table has. */
    val columnCount: Double

    /** The type of the column at `columnIndex`. */
    fun columnType(columnIndex: Double): DuckDBType

    /** Closes the appender synchronously (buffered rows are not flushed automatically). */
    fun closeSync(): Unit

    /** Flushes the buffered rows to the table. */
    fun flushSync(): Unit

    /** Discards the buffered rows. */
    fun clear(): Unit

    /** Finishes the current row. */
    fun endRow(): Unit

    /** Appends the column's default value. */
    fun appendDefault(): Unit

    /** Appends a BOOLEAN. */
    fun appendBoolean(value: Boolean): Unit

    /** Appends a TINYINT. */
    fun appendTinyInt(value: Double): Unit

    /** Appends a SMALLINT. */
    fun appendSmallInt(value: Double): Unit

    /** Appends an INTEGER. */
    fun appendInteger(value: Double): Unit

    /** Appends a BIGINT. */
    fun appendBigInt(value: JsBigInt): Unit

    /** Appends a HUGEINT. */
    fun appendHugeInt(value: JsBigInt): Unit

    /** Appends a UTINYINT. */
    fun appendUTinyInt(value: Double): Unit

    /** Appends a USMALLINT. */
    fun appendUSmallInt(value: Double): Unit

    /** Appends a UINTEGER. */
    fun appendUInteger(value: Double): Unit

    /** Appends a UBIGINT. */
    fun appendUBigInt(value: JsBigInt): Unit

    /** Appends a UHUGEINT. */
    fun appendUHugeInt(value: JsBigInt): Unit

    /** Appends a DECIMAL. */
    fun appendDecimal(value: DuckDBDecimalValue): Unit

    /** Appends a FLOAT. */
    fun appendFloat(value: Double): Unit

    /** Appends a DOUBLE. */
    fun appendDouble(value: Double): Unit

    /** Appends a DATE. */
    fun appendDate(value: DuckDBDateValue): Unit

    /** Appends a TIME. */
    fun appendTime(value: DuckDBTimeValue): Unit

    /** Appends a TIME WITH TIME ZONE. */
    fun appendTimeTZ(value: DuckDBTimeTZValue): Unit

    /** Appends a TIMESTAMP. */
    fun appendTimestamp(value: DuckDBTimestampValue): Unit

    /** Appends a TIMESTAMP WITH TIME ZONE. */
    fun appendTimestampTZ(value: DuckDBTimestampTZValue): Unit

    /** Appends a nanosecond TIMESTAMP WITH TIME ZONE. */
    fun appendTimestampTZNanoseconds(value: DuckDBTimestampTZNanosecondsValue): Unit

    /** Appends a seconds-resolution TIMESTAMP. */
    fun appendTimestampSeconds(value: DuckDBTimestampSecondsValue): Unit

    /** Appends a millisecond-resolution TIMESTAMP. */
    fun appendTimestampMilliseconds(value: DuckDBTimestampMillisecondsValue): Unit

    /** Appends a nanosecond-resolution TIMESTAMP. */
    fun appendTimestampNanoseconds(value: DuckDBTimestampNanosecondsValue): Unit

    /** Appends an INTERVAL. */
    fun appendInterval(value: DuckDBIntervalValue): Unit

    /** Appends a VARCHAR. */
    fun appendVarchar(value: String): Unit

    /** Appends a BLOB. */
    fun appendBlob(value: Uint8Array<*>): Unit

    /** Appends an ENUM value; `type` is the column's enum type. */
    fun appendEnum(value: String, type: DuckDBType): Unit

    /** Appends a LIST (a list value or an array of values). */
    fun appendList(value: JsAny, type: DuckDBType?): Unit

    /** Appends a STRUCT (a struct value or a plain object). */
    fun appendStruct(value: JsAny, type: DuckDBType?): Unit

    /** Appends a TUPLE (a tuple value or an array of values). */
    fun appendTuple(value: JsAny, type: DuckDBType?): Unit

    /** Appends a MAP. */
    fun appendMap(value: DuckDBMapValue, type: DuckDBType?): Unit

    /** Appends an ARRAY (an array value or an array of values). */
    fun appendArray(value: JsAny, type: DuckDBType?): Unit

    /** Appends a UNION value. */
    fun appendUnion(value: DuckDBUnionValue, type: DuckDBType?): Unit

    /** Appends a UUID. */
    fun appendUUID(value: DuckDBUUIDValue): Unit

    /** Appends a BIT. */
    fun appendBit(value: DuckDBBitValue): Unit

    /** Appends a BIGNUM. */
    fun appendBigNum(value: JsBigInt): Unit

    /** Appends a VARIANT. */
    fun appendVariant(value: DuckDBVariantValue?): Unit

    /** Appends SQL NULL. */
    fun appendNull(): Unit

    /** Appends any value, optionally with its explicit type. */
    fun appendValue(value: DuckDBValue?, type: DuckDBType?): Unit

    /** Appends every row of `dataChunk`. */
    fun appendDataChunk(dataChunk: DuckDBDataChunk): Unit
}
