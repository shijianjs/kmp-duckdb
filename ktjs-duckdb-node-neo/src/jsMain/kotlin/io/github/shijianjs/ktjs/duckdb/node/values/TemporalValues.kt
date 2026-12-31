package io.github.shijianjs.ktjs.duckdb.node.values

import io.github.shijianjs.ktjs.duckdb.node.construct1
import io.github.shijianjs.ktjs.duckdb.node.construct2
import io.github.shijianjs.ktjs.duckdb.node.construct3
import io.github.shijianjs.ktjs.duckdb.node.duckdbModule
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/*
 * Temporal value wrappers (`lib/values/DuckDB*Time*Value.d.ts`). Constructors live on the module's
 * class values, so Kotlin builds instances through the small `constructN` helpers and the upstream
 * factory names (`dateValue`, `timeValue`, …); statics are reachable through `DuckDBNodeApi`.
 */

/** Upstream `class DuckDBDateValue`: a DATE value, as days since 1970-01-01. */
external interface DuckDBDateValue {
    /** Days since the Unix epoch. */
    val days: Double

    /** Whether the value is finite (not `PosInf` / `NegInf`). */
    val isFinite: Boolean

    /** Upstream's `toString`: the ISO date. */
    override fun toString(): String

    /** The date split into calendar parts. */
    fun toParts(): JsAny
}

/** The static side of upstream `class DuckDBDateValue`. */
external interface DuckDBDateValueStatics {
    /** Builds a `DuckDBDateValue` from calendar parts. */
    fun fromParts(parts: JsAny): DuckDBDateValue

    /** 1970-01-01. */
    val Epoch: DuckDBDateValue

    /** The largest representable date. */
    val Max: DuckDBDateValue

    /** The smallest representable date. */
    val Min: DuckDBDateValue

    /** Positive infinity. */
    val PosInf: DuckDBDateValue

    /** Negative infinity. */
    val NegInf: DuckDBDateValue
}

/** Upstream `class DuckDBTimeValue`: a TIME value, as microseconds since midnight. */
external interface DuckDBTimeValue {
    /** Microseconds since midnight. */
    val micros: JsBigInt

    /** Upstream's `toString`: the ISO time. */
    override fun toString(): String

    /** The time split into calendar parts. */
    fun toParts(): JsAny
}

/** The static side of upstream `class DuckDBTimeValue`. */
external interface DuckDBTimeValueStatics {
    /** Builds a `DuckDBTimeValue` from time parts. */
    fun fromParts(parts: JsAny): DuckDBTimeValue

    /** The largest representable time. */
    val Max: DuckDBTimeValue

    /** The smallest representable time. */
    val Min: DuckDBTimeValue
}

/** Upstream `class DuckDBTimeNSValue`: a nanosecond-resolution TIME value. */
external interface DuckDBTimeNSValue {
    /** Nanoseconds since midnight. */
    val nanos: JsBigInt

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBTimeNSValue`. */
external interface DuckDBTimeNSValueStatics {
    /** The largest representable value. */
    val Max: DuckDBTimeNSValue

    /** The smallest representable value. */
    val Min: DuckDBTimeNSValue
}

/** Upstream `class DuckDBTimeTZValue`: a TIME WITH TIME ZONE value. */
external interface DuckDBTimeTZValue {
    /** Packed bit representation (micros + inverted encoded offset). */
    val bits: JsBigInt

    /** Microseconds since midnight. */
    val micros: JsBigInt

    /** UTC offset in seconds, from -57599 to 57599. */
    val offset: Double

    /** Upstream's `toString`. */
    override fun toString(): String

    /** The time split into micros and offset. */
    fun toParts(): JsAny
}

/** The static side of upstream `class DuckDBTimeTZValue`. */
external interface DuckDBTimeTZValueStatics {
    /** Number of bits used for the micros field. */
    val TimeBits: Double

    /** Number of bits used for the encoded offset field. */
    val OffsetBits: Double

    /** Largest offset in seconds. */
    val MaxOffset: Double

    /** Smallest offset in seconds. */
    val MinOffset: Double

    /** Largest micros value. */
    val MaxMicros: JsBigInt

    /** Smallest micros value. */
    val MinMicros: JsBigInt

    /** Builds a value from its packed bits. */
    fun fromBits(bits: JsBigInt): DuckDBTimeTZValue

    /** Builds a value from micros and a UTC offset in seconds. */
    fun fromMicrosAndOffset(micros: JsBigInt, offset: Double): DuckDBTimeTZValue

    /** Builds a value from time-with-zone parts. */
    fun fromParts(parts: JsAny): DuckDBTimeTZValue

    /** The largest representable value. */
    val Max: DuckDBTimeTZValue

    /** The smallest representable value. */
    val Min: DuckDBTimeTZValue
}

/** Upstream `class DuckDBTimestampValue`: a TIMESTAMP value, as microseconds since the epoch. */
external interface DuckDBTimestampValue {
    /** Microseconds since the Unix epoch. */
    val micros: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`. */
    override fun toString(): String

    /** The timestamp split into calendar parts. */
    fun toParts(): JsAny
}

/** The static side of upstream `class DuckDBTimestampValue`. */
external interface DuckDBTimestampValueStatics {
    /** Builds a `DuckDBTimestampValue` from timestamp parts. */
    fun fromParts(parts: JsAny): DuckDBTimestampValue

    /** The Unix epoch. */
    val Epoch: DuckDBTimestampValue

    /** The largest representable value. */
    val Max: DuckDBTimestampValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampValue
}

/** Upstream `class DuckDBTimestampTZValue`: a TIMESTAMP WITH TIME ZONE value. */
external interface DuckDBTimestampTZValue {
    /** Microseconds since the Unix epoch. */
    val micros: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`, in the configured timezone offset. */
    override fun toString(): String

    /** The timestamp split into calendar parts. */
    fun toParts(): JsAny
}

/** The static side of upstream `class DuckDBTimestampTZValue`. */
external interface DuckDBTimestampTZValueStatics {
    /** The timezone offset in minutes used when formatting. */
    var timezoneOffsetInMinutes: Double

    /** Builds a value from timestamp parts. */
    fun fromParts(parts: JsAny): DuckDBTimestampTZValue

    /** The Unix epoch. */
    val Epoch: DuckDBTimestampTZValue

    /** The largest representable value. */
    val Max: DuckDBTimestampTZValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampTZValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampTZValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampTZValue
}

/** Upstream `class DuckDBTimestampSecondsValue`: seconds since the epoch. */
external interface DuckDBTimestampSecondsValue {
    /** Seconds since the Unix epoch. */
    val seconds: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBTimestampSecondsValue`. */
external interface DuckDBTimestampSecondsValueStatics {
    /** The Unix epoch. */
    val Epoch: DuckDBTimestampSecondsValue

    /** The largest representable value. */
    val Max: DuckDBTimestampSecondsValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampSecondsValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampSecondsValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampSecondsValue
}

/** Upstream `class DuckDBTimestampMillisecondsValue`: milliseconds since the epoch. */
external interface DuckDBTimestampMillisecondsValue {
    /** Milliseconds since the Unix epoch. */
    val millis: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBTimestampMillisecondsValue`. */
external interface DuckDBTimestampMillisecondsValueStatics {
    /** The Unix epoch. */
    val Epoch: DuckDBTimestampMillisecondsValue

    /** The largest representable value. */
    val Max: DuckDBTimestampMillisecondsValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampMillisecondsValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampMillisecondsValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampMillisecondsValue
}

/** Upstream `class DuckDBTimestampNanosecondsValue`: nanoseconds since the epoch. */
external interface DuckDBTimestampNanosecondsValue {
    /** Nanoseconds since the Unix epoch. */
    val nanos: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBTimestampNanosecondsValue`. */
external interface DuckDBTimestampNanosecondsValueStatics {
    /** The Unix epoch. */
    val Epoch: DuckDBTimestampNanosecondsValue

    /** The largest representable value. */
    val Max: DuckDBTimestampNanosecondsValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampNanosecondsValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampNanosecondsValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampNanosecondsValue
}

/** Upstream `class DuckDBTimestampTZNanosecondsValue`: nanoseconds since the epoch with timezone. */
external interface DuckDBTimestampTZNanosecondsValue {
    /** Nanoseconds since the Unix epoch. */
    val nanos: JsBigInt

    /** Whether the value is finite. */
    val isFinite: Boolean

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBTimestampTZNanosecondsValue`. */
external interface DuckDBTimestampTZNanosecondsValueStatics {
    /** The Unix epoch. */
    val Epoch: DuckDBTimestampTZNanosecondsValue

    /** The largest representable value. */
    val Max: DuckDBTimestampTZNanosecondsValue

    /** The smallest representable value. */
    val Min: DuckDBTimestampTZNanosecondsValue

    /** Positive infinity. */
    val PosInf: DuckDBTimestampTZNanosecondsValue

    /** Negative infinity. */
    val NegInf: DuckDBTimestampTZNanosecondsValue
}

/** Upstream `class DuckDBIntervalValue`: months, days and microseconds. */
external interface DuckDBIntervalValue {
    /** Whole months. */
    val months: Double

    /** Whole days. */
    val days: Double

    /** Microseconds. */
    val micros: JsBigInt

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** The static side of upstream `class DuckDBIntervalValue`. */
external interface DuckDBIntervalValueStatics

/** Upstream's `dateValue(daysOrParts)`: builds a `DuckDBDateValue` from days since the epoch. */
fun dateValue(days: Double): DuckDBDateValue =
    construct1(duckdbModule.DuckDBDateValue, days.unsafeCast<JsAny>()).unsafeCast<DuckDBDateValue>()

/** Upstream's `dateValue(parts)`: builds a `DuckDBDateValue` from calendar parts. */
fun dateValue(parts: JsAny): DuckDBDateValue =
    construct1(duckdbModule.DuckDBDateValue, parts).unsafeCast<DuckDBDateValue>()

/** Upstream's `timeValue(micros)`: builds a `DuckDBTimeValue` from microseconds since midnight. */
fun timeValue(micros: JsBigInt): DuckDBTimeValue =
    construct1(duckdbModule.DuckDBTimeValue, micros).unsafeCast<DuckDBTimeValue>()

/** Upstream's `timeValue(parts)`: builds a `DuckDBTimeValue` from time parts. */
fun timeValue(parts: JsAny): DuckDBTimeValue =
    construct1(duckdbModule.DuckDBTimeValue, parts).unsafeCast<DuckDBTimeValue>()

/** Upstream's `timeNSValue(nanos)`: builds a `DuckDBTimeNSValue`. */
fun timeNSValue(nanos: JsBigInt): DuckDBTimeNSValue =
    construct1(duckdbModule.DuckDBTimeNSValue, nanos).unsafeCast<DuckDBTimeNSValue>()

/** Upstream's `timeTZValue(micros, offset)`: builds a `DuckDBTimeTZValue` from micros and offset. */
fun timeTZValue(micros: JsBigInt, offset: Double): DuckDBTimeTZValue =
    construct2(duckdbModule.DuckDBTimeTZValue, micros, offset.unsafeCast<JsAny>()).unsafeCast<DuckDBTimeTZValue>()

/** Upstream's `timestampValue(micros)`: builds a `DuckDBTimestampValue` from microseconds since epoch. */
fun timestampValue(micros: JsBigInt): DuckDBTimestampValue =
    construct1(duckdbModule.DuckDBTimestampValue, micros).unsafeCast<DuckDBTimestampValue>()

/** Upstream's `timestampValue(parts)`: builds a `DuckDBTimestampValue` from timestamp parts. */
fun timestampValue(parts: JsAny): DuckDBTimestampValue =
    construct1(duckdbModule.DuckDBTimestampValue, parts).unsafeCast<DuckDBTimestampValue>()

/** Upstream's `timestampTZValue(micros)`: builds a `DuckDBTimestampTZValue`. */
fun timestampTZValue(micros: JsBigInt): DuckDBTimestampTZValue =
    construct1(duckdbModule.DuckDBTimestampTZValue, micros).unsafeCast<DuckDBTimestampTZValue>()

/** Upstream's `timestampTZValue(parts)`: builds a `DuckDBTimestampTZValue` from timestamp parts. */
fun timestampTZValue(parts: JsAny): DuckDBTimestampTZValue =
    construct1(duckdbModule.DuckDBTimestampTZValue, parts).unsafeCast<DuckDBTimestampTZValue>()

/** Upstream's `timestampSecondsValue(seconds)`: builds a seconds-resolution timestamp. */
fun timestampSecondsValue(seconds: JsBigInt): DuckDBTimestampSecondsValue =
    construct1(duckdbModule.DuckDBTimestampSecondsValue, seconds).unsafeCast<DuckDBTimestampSecondsValue>()

/** Upstream's `timestampMillisValue(millis)`: builds a millisecond-resolution timestamp. */
fun timestampMillisValue(millis: JsBigInt): DuckDBTimestampMillisecondsValue =
    construct1(duckdbModule.DuckDBTimestampMillisecondsValue, millis).unsafeCast<DuckDBTimestampMillisecondsValue>()

/** Upstream's `timestampNanosValue(nanos)`: builds a nanosecond-resolution timestamp. */
fun timestampNanosValue(nanos: JsBigInt): DuckDBTimestampNanosecondsValue =
    construct1(duckdbModule.DuckDBTimestampNanosecondsValue, nanos).unsafeCast<DuckDBTimestampNanosecondsValue>()

/** Upstream's `timestampTZNanosValue(nanos)`: builds a timezone-aware nanosecond timestamp. */
fun timestampTZNanosValue(nanos: JsBigInt): DuckDBTimestampTZNanosecondsValue =
    construct1(duckdbModule.DuckDBTimestampTZNanosecondsValue, nanos).unsafeCast<DuckDBTimestampTZNanosecondsValue>()

/** Upstream's `intervalValue(months, days, micros)`: builds a `DuckDBIntervalValue`. */
fun intervalValue(months: Double, days: Double, micros: JsBigInt): DuckDBIntervalValue =
    construct3(
        duckdbModule.DuckDBIntervalValue,
        months.unsafeCast<JsAny>(),
        days.unsafeCast<JsAny>(),
        micros,
    ).unsafeCast<DuckDBIntervalValue>()
