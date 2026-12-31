@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.builder

import io.github.shijianjs.ktjs.arrow.Builder
import io.github.shijianjs.ktjs.arrow.BuilderOptions
import io.github.shijianjs.ktjs.arrow.FixedWidthBuilder

/** Upstream `class BoolBuilder`: builds a boolean column. */
external class BoolBuilder(options: BuilderOptions) : Builder {
    /** Writes a boolean at `index` without the null check. */
    fun setValue(index: Double, value: Boolean): Unit
}

/** Upstream `class NullBuilder`: builds an all-null column. */
external class NullBuilder(options: BuilderOptions) : Builder

/** Upstream `class DateBuilder`: the base of the date builders. */
external open class DateBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class DateDayBuilder`: builds `DateDay` values (days since the epoch). */
external class DateDayBuilder(options: BuilderOptions) : DateBuilder

/** Upstream `class DateMillisecondBuilder`: builds `DateMillisecond` values. */
external class DateMillisecondBuilder(options: BuilderOptions) : DateBuilder

/** Upstream `class DecimalBuilder`: builds `Decimal` values. */
external class DecimalBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class FixedSizeBinaryBuilder`: builds `FixedSizeBinary` values. */
external class FixedSizeBinaryBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class FloatBuilder`: the base of the floating-point builders. */
external open class FloatBuilder(options: BuilderOptions) : FixedWidthBuilder {
    /** Writes a floating-point value at `index`. */
    fun setValue(index: Double, value: Double): Unit
}

/** Upstream `class Float16Builder`. */
external class Float16Builder(options: BuilderOptions) : FloatBuilder

/** Upstream `class Float32Builder`. */
external class Float32Builder(options: BuilderOptions) : FloatBuilder

/** Upstream `class Float64Builder`. */
external class Float64Builder(options: BuilderOptions) : FloatBuilder

/** Upstream `class IntBuilder`: the base of the integer builders. */
external open class IntBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class Int8Builder`. */
external class Int8Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Int16Builder`. */
external class Int16Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Int32Builder`. */
external class Int32Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Int64Builder`. */
external class Int64Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Uint8Builder`. */
external class Uint8Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Uint16Builder`. */
external class Uint16Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Uint32Builder`. */
external class Uint32Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class Uint64Builder`. */
external class Uint64Builder(options: BuilderOptions) : IntBuilder

/** Upstream `class TimeBuilder`: the base of the time builders. */
external open class TimeBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class TimeSecondBuilder`. */
external class TimeSecondBuilder(options: BuilderOptions) : TimeBuilder

/** Upstream `class TimeMillisecondBuilder`. */
external class TimeMillisecondBuilder(options: BuilderOptions) : TimeBuilder

/** Upstream `class TimeMicrosecondBuilder`. */
external class TimeMicrosecondBuilder(options: BuilderOptions) : TimeBuilder

/** Upstream `class TimeNanosecondBuilder`. */
external class TimeNanosecondBuilder(options: BuilderOptions) : TimeBuilder

/** Upstream `class TimestampBuilder`: the base of the timestamp builders. */
external open class TimestampBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class TimestampSecondBuilder`. */
external class TimestampSecondBuilder(options: BuilderOptions) : TimestampBuilder

/** Upstream `class TimestampMillisecondBuilder`. */
external class TimestampMillisecondBuilder(options: BuilderOptions) : TimestampBuilder

/** Upstream `class TimestampMicrosecondBuilder`. */
external class TimestampMicrosecondBuilder(options: BuilderOptions) : TimestampBuilder

/** Upstream `class TimestampNanosecondBuilder`. */
external class TimestampNanosecondBuilder(options: BuilderOptions) : TimestampBuilder

/** Upstream `class IntervalBuilder`: the base of the interval builders. */
external open class IntervalBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class IntervalDayTimeBuilder`. */
external class IntervalDayTimeBuilder(options: BuilderOptions) : IntervalBuilder

/** Upstream `class IntervalYearMonthBuilder`. */
external class IntervalYearMonthBuilder(options: BuilderOptions) : IntervalBuilder

/** Upstream `class IntervalMonthDayNanoBuilder`. */
external class IntervalMonthDayNanoBuilder(options: BuilderOptions) : IntervalBuilder

/** Upstream `class DurationBuilder`: the base of the duration builders. */
external open class DurationBuilder(options: BuilderOptions) : FixedWidthBuilder

/** Upstream `class DurationSecondBuilder`. */
external class DurationSecondBuilder(options: BuilderOptions) : DurationBuilder

/** Upstream `class DurationMillisecondBuilder`. */
external class DurationMillisecondBuilder(options: BuilderOptions) : DurationBuilder

/** Upstream `class DurationMicrosecondBuilder`. */
external class DurationMicrosecondBuilder(options: BuilderOptions) : DurationBuilder

/** Upstream `class DurationNanosecondBuilder`. */
external class DurationNanosecondBuilder(options: BuilderOptions) : DurationBuilder
