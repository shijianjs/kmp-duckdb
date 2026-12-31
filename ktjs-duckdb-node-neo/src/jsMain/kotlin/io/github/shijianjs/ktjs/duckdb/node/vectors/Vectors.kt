package io.github.shijianjs.ktjs.duckdb.node.vectors

import io.github.shijianjs.ktjs.duckdb.node.DuckDBType
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBValue
import kotlin.js.JsAny

/*
 * The vector types of `@duckdb/node-api/lib/vectors`. They are plain external interfaces over
 * the JS prototypes: the concrete class exposes typed `getItem` / `setItem`, which Kotlin models
 * on the base [DuckDBVector] with the union [DuckDBValue] type (the subtype interfaces below
 * exist to name the concrete vector types in signatures).
 */

/** Upstream `abstract class DuckDBVector`: native access to one column of a data chunk. */
external interface DuckDBVector {
    /** The type of the vector's column. */
    val type: DuckDBType

    /** The number of rows the vector holds. */
    val itemCount: Double

    /** The value at `itemIndex`, or `null` when the slot is SQL NULL. */
    fun getItem(itemIndex: Double): DuckDBValue?

    /** Writes `value` at `itemIndex`. */
    fun setItem(itemIndex: Double, value: DuckDBValue?)

    /** Flushes pending writes to the underlying DuckDB vector. */
    fun flush()

    /** A sub-vector of `length` items starting at `offset`. */
    fun slice(offset: Double, length: Double): DuckDBVector

    /** Every item as a Kotlin array (`null` for SQL NULL). */
    fun toArray(): Array<DuckDBValue?>
}

/** Upstream `class DuckDBValidity`: the validity bitmap of a vector. */
external interface DuckDBValidity {
    /** Whether the item at `itemIndex` is valid (not NULL). */
    fun itemValid(itemIndex: Double): Boolean

    /** Marks the item at `itemIndex` valid or null. */
    fun setItemValid(itemIndex: Double, valid: Boolean)

    /** Writes the validity bits back into the raw vector. */
    fun flush(vector: JsAny)

    /** A sub-validity of `itemCount` items starting at `offset`. */
    fun slice(offset: Double, itemCount: Double): DuckDBValidity
}

/** Upstream `class DuckDBArrayVector`. */
external interface DuckDBArrayVector : DuckDBVector

/** Upstream `class DuckDBBigIntVector`. */
external interface DuckDBBigIntVector : DuckDBVector

/** Upstream `class DuckDBBigNumVector`. */
external interface DuckDBBigNumVector : DuckDBVector

/** Upstream `class DuckDBBitVector`. */
external interface DuckDBBitVector : DuckDBVector

/** Upstream `class DuckDBBlobVector`. */
external interface DuckDBBlobVector : DuckDBVector

/** Upstream `class DuckDBBooleanVector`. */
external interface DuckDBBooleanVector : DuckDBVector

/** Upstream `class DuckDBDateVector`. */
external interface DuckDBDateVector : DuckDBVector

/** Upstream `class DuckDBDecimal128Vector`. */
external interface DuckDBDecimal128Vector : DuckDBVector

/** Upstream `class DuckDBDecimal16Vector`. */
external interface DuckDBDecimal16Vector : DuckDBVector

/** Upstream `class DuckDBDecimal32Vector`. */
external interface DuckDBDecimal32Vector : DuckDBVector

/** Upstream `class DuckDBDecimal64Vector`. */
external interface DuckDBDecimal64Vector : DuckDBVector

/** Upstream `class DuckDBDoubleVector`. */
external interface DuckDBDoubleVector : DuckDBVector

/** Upstream `class DuckDBEnum16Vector`. */
external interface DuckDBEnum16Vector : DuckDBVector

/** Upstream `class DuckDBEnum32Vector`. */
external interface DuckDBEnum32Vector : DuckDBVector

/** Upstream `class DuckDBEnum8Vector`. */
external interface DuckDBEnum8Vector : DuckDBVector

/** Upstream `class DuckDBFloatVector`. */
external interface DuckDBFloatVector : DuckDBVector

/** Upstream `class DuckDBGeometryVector`. */
external interface DuckDBGeometryVector : DuckDBVector

/** Upstream `class DuckDBHugeIntVector`. */
external interface DuckDBHugeIntVector : DuckDBVector

/** Upstream `class DuckDBIntegerVector`. */
external interface DuckDBIntegerVector : DuckDBVector

/** Upstream `class DuckDBIntervalVector`. */
external interface DuckDBIntervalVector : DuckDBVector

/** Upstream `class DuckDBListVector`. */
external interface DuckDBListVector : DuckDBVector

/** Upstream `class DuckDBMapVector`. */
external interface DuckDBMapVector : DuckDBVector

/** Upstream `class DuckDBSmallIntVector`. */
external interface DuckDBSmallIntVector : DuckDBVector

/** Upstream `class DuckDBSQLNullVector`. */
external interface DuckDBSQLNullVector : DuckDBVector

/** Upstream `class DuckDBStructVector`. */
external interface DuckDBStructVector : DuckDBVector

/** Upstream `class DuckDBTimeNSVector`. */
external interface DuckDBTimeNSVector : DuckDBVector

/** Upstream `class DuckDBTimeTZVector`. */
external interface DuckDBTimeTZVector : DuckDBVector

/** Upstream `class DuckDBTimeVector`. */
external interface DuckDBTimeVector : DuckDBVector

/** Upstream `class DuckDBTimestampMillisecondsVector`. */
external interface DuckDBTimestampMillisecondsVector : DuckDBVector

/** Upstream `class DuckDBTimestampNanosecondsVector`. */
external interface DuckDBTimestampNanosecondsVector : DuckDBVector

/** Upstream `class DuckDBTimestampSecondsVector`. */
external interface DuckDBTimestampSecondsVector : DuckDBVector

/** Upstream `class DuckDBTimestampTZVector`. */
external interface DuckDBTimestampTZVector : DuckDBVector

/** Upstream `class DuckDBTimestampTZNanosecondsVector`. */
external interface DuckDBTimestampTZNanosecondsVector : DuckDBVector

/** Upstream `class DuckDBTimestampVector`. */
external interface DuckDBTimestampVector : DuckDBVector

/** Upstream `class DuckDBTinyIntVector`. */
external interface DuckDBTinyIntVector : DuckDBVector

/** Upstream `class DuckDBTupleVector`. */
external interface DuckDBTupleVector : DuckDBVector

/** Upstream `class DuckDBUBigIntVector`. */
external interface DuckDBUBigIntVector : DuckDBVector

/** Upstream `class DuckDBUHugeIntVector`. */
external interface DuckDBUHugeIntVector : DuckDBVector

/** Upstream `class DuckDBUIntegerVector`. */
external interface DuckDBUIntegerVector : DuckDBVector

/** Upstream `class DuckDBUSmallIntVector`. */
external interface DuckDBUSmallIntVector : DuckDBVector

/** Upstream `class DuckDBUTinyIntVector`. */
external interface DuckDBUTinyIntVector : DuckDBVector

/** Upstream `class DuckDBUUIDVector`. */
external interface DuckDBUUIDVector : DuckDBVector

/** Upstream `class DuckDBUnionVector`. */
external interface DuckDBUnionVector : DuckDBVector

/** Upstream `class DuckDBVarCharVector`. */
external interface DuckDBVarCharVector : DuckDBVector

/** Upstream `class DuckDBVariantVector`. */
external interface DuckDBVariantVector : DuckDBVector
