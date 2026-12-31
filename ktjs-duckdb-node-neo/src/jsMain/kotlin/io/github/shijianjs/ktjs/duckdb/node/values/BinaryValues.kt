package io.github.shijianjs.ktjs.duckdb.node.values

import io.github.shijianjs.ktjs.duckdb.node.construct1
import io.github.shijianjs.ktjs.duckdb.node.construct3
import io.github.shijianjs.ktjs.duckdb.node.duckdbModule
import js.typedarrays.Uint8Array
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/** Upstream `class DuckDBBlobValue`: a BLOB value, stored as raw bytes. */
external interface DuckDBBlobValue {
    /** The blob bytes. */
    val bytes: Uint8Array<*>

    /** Upstream's `toString`: DuckDB's BLOB-to-VARCHAR rendering. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBBlobValue`. */
external interface DuckDBBlobValueStatics {
    /** Parses a string in DuckDB's BLOB-to-VARCHAR format. */
    fun fromString(str: String): DuckDBBlobValue
}

/** Upstream `class DuckDBGeometryValue`: a GEOMETRY value, WKB-encoded. */
external interface DuckDBGeometryValue {
    /** The WKB bytes. */
    val bytes: Uint8Array<*>

    /** Upstream's `toString`: the WKB in DuckDB's BLOB-to-VARCHAR format. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBGeometryValue`. */
external interface DuckDBGeometryValueStatics {
    /** Parses a string in DuckDB's BLOB-to-VARCHAR format. */
    fun fromString(str: String): DuckDBGeometryValue
}

/** Upstream `class DuckDBBitValue`: a BIT string, packed into bytes. */
external interface DuckDBBitValue {
    /** The packed bit bytes. */
    val data: Uint8Array<*>

    /** The number of unused bits in the last byte. */
    fun padding(): Double

    /** The number of bits. */
    val length: Double

    /** The boolean at `index`. */
    fun getBool(index: Double): Boolean

    /** Every bit as booleans. */
    fun toBools(): Array<Boolean>

    /** The bit at `index`, as `0` or `1`. */
    fun getBit(index: Double): Double

    /** Every bit as `0` / `1`. */
    fun toBits(): Array<Double>

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBBitValue`. */
external interface DuckDBBitValueStatics {
    /** Parses a string of `0` / `1` characters. */
    fun fromString(str: String, on: String?): DuckDBBitValue

    /** Builds a bit value from `0` / `1` entries. */
    fun fromBits(bits: Array<Double>, on: Double?): DuckDBBitValue

    /** Builds a bit value from booleans. */
    fun fromBools(bools: Array<Boolean>): DuckDBBitValue

    /** Builds a bit value of `length` bits from a predicate. */
    fun fromLengthAndPredicate(length: Double, predicate: (Double) -> Boolean): DuckDBBitValue
}

/** Upstream `class DuckDBDecimalValue`: a DECIMAL value as scaled integer + width + scale. */
external interface DuckDBDecimalValue {
    /** Total digits. */
    val width: Double

    /** Fractional digits. */
    val scale: Double

    /** The scaled integer value (`value / 10^scale`). */
    val value: JsBigInt

    /** Upstream's `toString`. */
    override fun toString(): String

    /** Converts to a JS number. */
    fun toDouble(): Double
}

/** The static side of upstream `class DuckDBDecimalValue`. */
external interface DuckDBDecimalValueStatics {
    /** Builds a decimal from a JS number and the target width/scale. */
    fun fromDouble(double: Double, width: Double, scale: Double): DuckDBDecimalValue
}

/** Upstream `class DuckDBUUIDValue`: a UUID as an unsigned 128-bit integer. */
external interface DuckDBUUIDValue {
    /** The UUID as DuckDB's stored `HUGEINT`. */
    val hugeint: JsBigInt

    /** The UUID as an unsigned 128-bit integer. */
    fun toUint128(): JsBigInt

    /** Upstream's `toString`: the canonical UUID string. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBUUIDValue`. */
external interface DuckDBUUIDValueStatics {
    /** Builds a UUID from an unsigned 128-bit integer. */
    fun fromUint128(uint128: JsBigInt): DuckDBUUIDValue

    /** Builds a UUID from DuckDB's stored `HUGEINT`. */
    fun fromStoredHugeInt(hugeint: JsBigInt): DuckDBUUIDValue

    /** The largest UUID. */
    val Max: DuckDBUUIDValue

    /** The smallest UUID. */
    val Min: DuckDBUUIDValue
}

/** Upstream's `blobValue(input)`: builds a `DuckDBBlobValue` from bytes or a BLOB string. */
fun blobValue(input: JsAny): DuckDBBlobValue =
    construct1(duckdbModule.DuckDBBlobValue, input).unsafeCast<DuckDBBlobValue>()

/** Upstream's `geometryValue(input)`: builds a `DuckDBGeometryValue` from WKB bytes or string. */
fun geometryValue(input: JsAny): DuckDBGeometryValue =
    construct1(duckdbModule.DuckDBGeometryValue, input).unsafeCast<DuckDBGeometryValue>()

/** Upstream's `bitValue(input)`: builds a `DuckDBBitValue` from a BIT string or bit arrays. */
fun bitValue(input: JsAny): DuckDBBitValue =
    construct1(duckdbModule.DuckDBBitValue, input).unsafeCast<DuckDBBitValue>()

/** Upstream's `decimalValue(value, width, scale)`: builds a `DuckDBDecimalValue`. */
fun decimalValue(value: JsBigInt, width: Double, scale: Double): DuckDBDecimalValue =
    construct3(
        duckdbModule.DuckDBDecimalValue,
        value,
        width.unsafeCast<JsAny>(),
        scale.unsafeCast<JsAny>(),
    ).unsafeCast<DuckDBDecimalValue>()

/** Upstream's `uuidValue(uint128)`: builds a `DuckDBUUIDValue` from an unsigned 128-bit integer. */
fun uuidValue(uint128: JsBigInt): DuckDBUUIDValue =
    construct1(duckdbModule.DuckDBUUIDValue, uint128).unsafeCast<DuckDBUUIDValue>()
