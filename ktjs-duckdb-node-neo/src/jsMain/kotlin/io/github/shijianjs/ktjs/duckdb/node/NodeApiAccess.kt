package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBArrayValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBBitValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBBlobValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBDateValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBDecimalValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBGeometryValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBIntervalValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBListValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBMapValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBStructValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimeNSValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimeTZValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimeValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampMillisecondsValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampNanosecondsValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampSecondsValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampTZValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampTZNanosecondsValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTimestampValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBTupleValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBUUIDValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBUnionValueStatics
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBVariantValueStatics
import kotlin.js.JsAny

/*
 * `constructN` instantiate a class value of the module's default export with `new`. They exist
 * because the package is CommonJS-only: the classes are reachable as namespace properties, but
 * Kotlin cannot declare an `external class` constructor that calls `new` on another value's
 * property, so the `values` factories go through these helpers instead.
 */

/** `new ctor()` */
internal fun construct0(ctor: JsAny?): JsAny = js("new ctor()")

/** `new ctor(a)` */
internal fun construct1(ctor: JsAny?, a: JsAny?): JsAny = js("new ctor(a)")

/** `new ctor(a, b)` */
internal fun construct2(ctor: JsAny?, a: JsAny?, b: JsAny?): JsAny = js("new ctor(a, b)")

/** `new ctor(a, b, c)` */
internal fun construct3(ctor: JsAny?, a: JsAny?, b: JsAny?, c: JsAny?): JsAny = js("new ctor(a, b, c)")

/** `new ctor(a, b, c, d)` */
internal fun construct4(ctor: JsAny?, a: JsAny?, b: JsAny?, c: JsAny?, d: JsAny?): JsAny =
    js("new ctor(a, b, c, d)")

/**
 * The Kotlin-facing entry point of `@duckdb/node-api`.
 *
 * A plain Kotlin object rather than an `external` one: the classes come from the module's default
 * export (see `NodeApi.kt` for why), and this object only forwards them so callers write
 * `DuckDBNodeApi.DuckDBInstance.create(…)` the same way they would in TypeScript.
 */
object DuckDBNodeApi {
    /** The `DuckDBInstance` class value: [DuckDBInstanceStatics.create] and [DuckDBInstanceStatics.fromCache]. */
    val DuckDBInstance: DuckDBInstanceStatics get() = duckdbModule.DuckDBInstance

    /** The `DuckDBConnection` class value: [DuckDBConnectionStatics.create]. */
    val DuckDBConnection: DuckDBConnectionStatics get() = duckdbModule.DuckDBConnection

    /** The `DuckDBDataChunk` class value: [DuckDBDataChunkStatics.create]. */
    val DuckDBDataChunk: DuckDBDataChunkStatics get() = duckdbModule.DuckDBDataChunk

    /** The `DuckDBDataChunkWriter` class value: [DuckDBDataChunkWriterStatics.forAppender]. */
    val DuckDBDataChunkWriter: DuckDBDataChunkWriterStatics get() = duckdbModule.DuckDBDataChunkWriter

    /** The `DuckDBInstanceCache` class value: [DuckDBInstanceCacheStatics.singleton]. */
    val DuckDBInstanceCache: DuckDBInstanceCacheStatics get() = duckdbModule.DuckDBInstanceCache

    /** The `DuckDBScalarFunction` class value: [DuckDBScalarFunctionStatics.create]. */
    val DuckDBScalarFunction: DuckDBScalarFunctionStatics get() = duckdbModule.DuckDBScalarFunction

    /** The `DuckDBTableFunction` class value: [DuckDBTableFunctionStatics.create]. */
    val DuckDBTableFunction: DuckDBTableFunctionStatics get() = duckdbModule.DuckDBTableFunction

    /** The `DuckDBArrayValue` class value: statics of the ARRAY wrapper. */
    val DuckDBArrayValue: DuckDBArrayValueStatics get() = duckdbModule.DuckDBArrayValue

    /** The `DuckDBBitValue` class value: [DuckDBBitValueStatics.fromString] and friends. */
    val DuckDBBitValue: DuckDBBitValueStatics get() = duckdbModule.DuckDBBitValue

    /** The `DuckDBBlobValue` class value: [DuckDBBlobValueStatics.fromString]. */
    val DuckDBBlobValue: DuckDBBlobValueStatics get() = duckdbModule.DuckDBBlobValue

    /** The `DuckDBDateValue` class value: [DuckDBDateValueStatics.fromParts], `Epoch`, `Max`, … */
    val DuckDBDateValue: DuckDBDateValueStatics get() = duckdbModule.DuckDBDateValue

    /** The `DuckDBDecimalValue` class value: [DuckDBDecimalValueStatics.fromDouble]. */
    val DuckDBDecimalValue: DuckDBDecimalValueStatics get() = duckdbModule.DuckDBDecimalValue

    /** The `DuckDBGeometryValue` class value: [DuckDBGeometryValueStatics.fromString]. */
    val DuckDBGeometryValue: DuckDBGeometryValueStatics get() = duckdbModule.DuckDBGeometryValue

    /** The `DuckDBIntervalValue` class value: statics of the INTERVAL wrapper. */
    val DuckDBIntervalValue: DuckDBIntervalValueStatics get() = duckdbModule.DuckDBIntervalValue

    /** The `DuckDBListValue` class value: statics of the LIST wrapper. */
    val DuckDBListValue: DuckDBListValueStatics get() = duckdbModule.DuckDBListValue

    /** The `DuckDBMapValue` class value: statics of the MAP wrapper. */
    val DuckDBMapValue: DuckDBMapValueStatics get() = duckdbModule.DuckDBMapValue

    /** The `DuckDBStructValue` class value: statics of the STRUCT wrapper. */
    val DuckDBStructValue: DuckDBStructValueStatics get() = duckdbModule.DuckDBStructValue

    /** The `DuckDBTimeNSValue` class value: [DuckDBTimeNSValueStatics.Max] / `Min`. */
    val DuckDBTimeNSValue: DuckDBTimeNSValueStatics get() = duckdbModule.DuckDBTimeNSValue

    /** The `DuckDBTimeTZValue` class value: [DuckDBTimeTZValueStatics.fromBits] and friends. */
    val DuckDBTimeTZValue: DuckDBTimeTZValueStatics get() = duckdbModule.DuckDBTimeTZValue

    /** The `DuckDBTimeValue` class value: [DuckDBTimeValueStatics.fromParts], `Max`, `Min`. */
    val DuckDBTimeValue: DuckDBTimeValueStatics get() = duckdbModule.DuckDBTimeValue

    /** The `DuckDBTimestampMillisecondsValue` class value: `Epoch`, `Max`, … */
    val DuckDBTimestampMillisecondsValue: DuckDBTimestampMillisecondsValueStatics
        get() = duckdbModule.DuckDBTimestampMillisecondsValue

    /** The `DuckDBTimestampNanosecondsValue` class value: `Epoch`, `Max`, … */
    val DuckDBTimestampNanosecondsValue: DuckDBTimestampNanosecondsValueStatics
        get() = duckdbModule.DuckDBTimestampNanosecondsValue

    /** The `DuckDBTimestampSecondsValue` class value: `Epoch`, `Max`, … */
    val DuckDBTimestampSecondsValue: DuckDBTimestampSecondsValueStatics
        get() = duckdbModule.DuckDBTimestampSecondsValue

    /** The `DuckDBTimestampTZValue` class value: [DuckDBTimestampTZValueStatics.fromParts] and friends. */
    val DuckDBTimestampTZValue: DuckDBTimestampTZValueStatics get() = duckdbModule.DuckDBTimestampTZValue

    /** The `DuckDBTimestampTZNanosecondsValue` class value: `Epoch`, `Max`, … */
    val DuckDBTimestampTZNanosecondsValue: DuckDBTimestampTZNanosecondsValueStatics
        get() = duckdbModule.DuckDBTimestampTZNanosecondsValue

    /** The `DuckDBTimestampValue` class value: [DuckDBTimestampValueStatics.fromParts], `Epoch`, … */
    val DuckDBTimestampValue: DuckDBTimestampValueStatics get() = duckdbModule.DuckDBTimestampValue

    /** The `DuckDBTupleValue` class value: statics of the TUPLE wrapper. */
    val DuckDBTupleValue: DuckDBTupleValueStatics get() = duckdbModule.DuckDBTupleValue

    /** The `DuckDBUUIDValue` class value: [DuckDBUUIDValueStatics.fromUint128] and friends. */
    val DuckDBUUIDValue: DuckDBUUIDValueStatics get() = duckdbModule.DuckDBUUIDValue

    /** The `DuckDBUnionValue` class value: statics of the UNION wrapper. */
    val DuckDBUnionValue: DuckDBUnionValueStatics get() = duckdbModule.DuckDBUnionValue

    /** The `DuckDBVariantValue` class value: statics of the VARIANT wrapper. */
    val DuckDBVariantValue: DuckDBVariantValueStatics get() = duckdbModule.DuckDBVariantValue
}
