@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.visitor

import kotlin.js.JsAny

/**
 * Upstream `abstract class Visitor`: the type-dispatched visitor base of `apache-arrow`.
 *
 * Upstream's subclassable contract has required `visitXxx` methods per type plus optional
 * type-specific ones; Kotlin declares them all on the external class, so a JS subclass written
 * against upstream's contract is usable as-is (calling a method that a particular subclass does
 * not define fails at runtime, just as it does in JS).
 */
external open class Visitor {
    /** Visits several nodes and returns one result per node. */
    fun visitMany(nodes: Array<JsAny?>, vararg args: Array<JsAny?>): Array<JsAny?>

    /** Visits one node. */
    fun visit(node: JsAny?, vararg args: JsAny?): JsAny?

    /** The visit function for `node`, or `null` when none is registered. */
    fun getVisitFn(node: JsAny?, throwIfNotFound: Boolean?): JsAny?

    /** The visit function for `typeId`, or `null` when none is registered. */
    fun getVisitFnByTypeId(typeId: JsAny, throwIfNotFound: Boolean?): JsAny?

    /** Visits a `Utf8View` node. */
    fun visitUtf8View(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `BinaryView` node. */
    fun visitBinaryView(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `LargeList` node. */
    fun visitLargeList(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Null` node. */
    fun visitNull(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Bool` node. */
    fun visitBool(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Int` node. */
    fun visitInt(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `Int8` node. */
    fun visitInt8(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `Int16` node. */
    fun visitInt16(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `Int32` node. */
    fun visitInt32(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `Int64` node. */
    fun visitInt64(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Uint8` node. */
    fun visitUint8(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Uint16` node. */
    fun visitUint16(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Uint32` node. */
    fun visitUint32(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Uint64` node. */
    fun visitUint64(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Float` node. */
    fun visitFloat(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Float16` node. */
    fun visitFloat16(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Float32` node. */
    fun visitFloat32(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Float64` node. */
    fun visitFloat64(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Utf8` node. */
    fun visitUtf8(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `LargeUtf8` node. */
    fun visitLargeUtf8(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Binary` node. */
    fun visitBinary(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `LargeBinary` node. */
    fun visitLargeBinary(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `FixedSizeBinary` node. */
    fun visitFixedSizeBinary(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Date` node. */
    fun visitDate(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DateDay` node. */
    fun visitDateDay(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DateMillisecond` node. */
    fun visitDateMillisecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Timestamp` node. */
    fun visitTimestamp(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimestampSecond` node. */
    fun visitTimestampSecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimestampMillisecond` node. */
    fun visitTimestampMillisecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimestampMicrosecond` node. */
    fun visitTimestampMicrosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimestampNanosecond` node. */
    fun visitTimestampNanosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Time` node. */
    fun visitTime(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimeSecond` node. */
    fun visitTimeSecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimeMillisecond` node. */
    fun visitTimeMillisecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimeMicrosecond` node. */
    fun visitTimeMicrosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `TimeNanosecond` node. */
    fun visitTimeNanosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Decimal` node. */
    fun visitDecimal(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `List` node. */
    fun visitList(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Struct` node. */
    fun visitStruct(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Union` node. */
    fun visitUnion(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DenseUnion` node. */
    fun visitDenseUnion(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `SparseUnion` node. */
    fun visitSparseUnion(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Dictionary` node. */
    fun visitDictionary(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Interval` node. */
    fun visitInterval(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `IntervalDayTime` node. */
    fun visitIntervalDayTime(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `IntervalYearMonth` node. */
    fun visitIntervalYearMonth(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits an `IntervalMonthDayNano` node. */
    fun visitIntervalMonthDayNano(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits any `Duration` node. */
    fun visitDuration(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DurationSecond` node. */
    fun visitDurationSecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DurationMillisecond` node. */
    fun visitDurationMillisecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DurationMicrosecond` node. */
    fun visitDurationMicrosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `DurationNanosecond` node. */
    fun visitDurationNanosecond(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `FixedSizeList` node. */
    fun visitFixedSizeList(node: JsAny?, vararg args: JsAny?): JsAny?

    /** Visits a `Map` node. */
    fun visitMap(node: JsAny?, vararg args: JsAny?): JsAny?
}
