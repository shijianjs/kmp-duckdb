@file:JsModule("@duckdb/node-api")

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
import kotlin.js.JsName
import kotlin.js.Promise

/*
 * `@duckdb/node-api` is a CommonJS package whose exports are assembled at runtime, so Node cannot
 * discover its named exports and `import { DuckDBInstance }` fails with "Named export not found".
 * Kotlin therefore imports the module's *default* export, which is the namespace object itself, and
 * reaches the classes through it: [duckdbModule] is typed as [DuckDBModule], so the member access is
 * still checked. `DuckDBNodeApi` in `NodeApiAccess.kt` is the Kotlin-facing entry point.
 *
 * Classes with static members cannot be modelled as a Kotlin `external class` (an external class
 * cannot carry a companion), so the statics live on the interfaces below. The class values are also
 * what the value constructors in the `values` package instantiate (through [construct1] and its
 * siblings in `NodeApiAccess.kt`).
 */

/** The module's default export: the namespace object holding the classes. */
@JsName("default")
external val duckdbModule: DuckDBModule

/** The classes `@duckdb/node-api` exports. */
external interface DuckDBModule {
    /** The `DuckDBInstance` class value, whose statics open and cache database instances. */
    val DuckDBInstance: DuckDBInstanceStatics

    /** The `DuckDBConnection` class value, whose statics open a connection on the shared cache. */
    val DuckDBConnection: DuckDBConnectionStatics

    /** The `DuckDBDataChunk` class value, whose `create` builds a chunk from types. */
    val DuckDBDataChunk: DuckDBDataChunkStatics

    /** The `DuckDBDataChunkWriter` class value, whose `forAppender` builds a writer. */
    val DuckDBDataChunkWriter: DuckDBDataChunkWriterStatics

    /** The `DuckDBInstanceCache` class value, whose `singleton` is the process-wide cache. */
    val DuckDBInstanceCache: DuckDBInstanceCacheStatics

    /** The `DuckDBScalarFunction` class value, whose `create` builds a scalar function. */
    val DuckDBScalarFunction: DuckDBScalarFunctionStatics

    /** The `DuckDBTableFunction` class value, whose `create` builds a table function. */
    val DuckDBTableFunction: DuckDBTableFunctionStatics

    /* Value wrapper class values: each carries the wrapper's statics and is what the `values` constructors call. */

    /** The `DuckDBArrayValue` class value. */
    val DuckDBArrayValue: DuckDBArrayValueStatics

    /** The `DuckDBBitValue` class value. */
    val DuckDBBitValue: DuckDBBitValueStatics

    /** The `DuckDBBlobValue` class value. */
    val DuckDBBlobValue: DuckDBBlobValueStatics

    /** The `DuckDBDateValue` class value. */
    val DuckDBDateValue: DuckDBDateValueStatics

    /** The `DuckDBDecimalValue` class value. */
    val DuckDBDecimalValue: DuckDBDecimalValueStatics

    /** The `DuckDBGeometryValue` class value. */
    val DuckDBGeometryValue: DuckDBGeometryValueStatics

    /** The `DuckDBIntervalValue` class value. */
    val DuckDBIntervalValue: DuckDBIntervalValueStatics

    /** The `DuckDBListValue` class value. */
    val DuckDBListValue: DuckDBListValueStatics

    /** The `DuckDBMapValue` class value. */
    val DuckDBMapValue: DuckDBMapValueStatics

    /** The `DuckDBStructValue` class value. */
    val DuckDBStructValue: DuckDBStructValueStatics

    /** The `DuckDBTimeNSValue` class value. */
    val DuckDBTimeNSValue: DuckDBTimeNSValueStatics

    /** The `DuckDBTimeTZValue` class value. */
    val DuckDBTimeTZValue: DuckDBTimeTZValueStatics

    /** The `DuckDBTimeValue` class value. */
    val DuckDBTimeValue: DuckDBTimeValueStatics

    /** The `DuckDBTimestampMillisecondsValue` class value. */
    val DuckDBTimestampMillisecondsValue: DuckDBTimestampMillisecondsValueStatics

    /** The `DuckDBTimestampNanosecondsValue` class value. */
    val DuckDBTimestampNanosecondsValue: DuckDBTimestampNanosecondsValueStatics

    /** The `DuckDBTimestampSecondsValue` class value. */
    val DuckDBTimestampSecondsValue: DuckDBTimestampSecondsValueStatics

    /** The `DuckDBTimestampTZValue` class value. */
    val DuckDBTimestampTZValue: DuckDBTimestampTZValueStatics

    /** The `DuckDBTimestampTZNanosecondsValue` class value. */
    val DuckDBTimestampTZNanosecondsValue: DuckDBTimestampTZNanosecondsValueStatics

    /** The `DuckDBTimestampValue` class value. */
    val DuckDBTimestampValue: DuckDBTimestampValueStatics

    /** The `DuckDBTupleValue` class value. */
    val DuckDBTupleValue: DuckDBTupleValueStatics

    /** The `DuckDBUUIDValue` class value. */
    val DuckDBUUIDValue: DuckDBUUIDValueStatics

    /** The `DuckDBUnionValue` class value. */
    val DuckDBUnionValue: DuckDBUnionValueStatics

    /** The `DuckDBVariantValue` class value. */
    val DuckDBVariantValue: DuckDBVariantValueStatics
}

/** The static side of upstream `class DuckDBInstance`. */
external interface DuckDBInstanceStatics {
    /** Opens (or creates) a database at `path`; it is a file path, or `null` for `:memory:`. */
    fun create(path: String?): Promise<DuckDBInstance>

    /** Opens (or creates) a database at `path` with configuration options. */
    fun create(path: String?, options: JsAny): Promise<DuckDBInstance>

    /** Opens a database through the process-wide instance cache; [create] bypasses it. */
    fun fromCache(path: String?): Promise<DuckDBInstance>

    /** Opens a database through the process-wide instance cache with configuration options. */
    fun fromCache(path: String?, options: JsAny): Promise<DuckDBInstance>
}

/** The static side of upstream `class DuckDBConnection`. */
external interface DuckDBConnectionStatics {
    /** Opens a connection on `instance`, or on the shared cache instance when omitted. */
    fun create(instance: DuckDBInstance?): Promise<DuckDBConnection>
}

/** Upstream `class DuckDBInstance`: one open database file or in-memory database. */
external interface DuckDBInstance {
    /** Opens a new connection to this database. */
    fun connect(): Promise<DuckDBConnection>

    /** Closes the database synchronously; open connections become unusable. */
    fun closeSync(): Unit
}
