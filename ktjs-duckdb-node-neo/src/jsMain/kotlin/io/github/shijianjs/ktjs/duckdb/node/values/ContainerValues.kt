package io.github.shijianjs.ktjs.duckdb.node.values

import io.github.shijianjs.ktjs.duckdb.node.DuckDBType
import io.github.shijianjs.ktjs.duckdb.node.construct1
import io.github.shijianjs.ktjs.duckdb.node.construct2
import io.github.shijianjs.ktjs.duckdb.node.duckdbModule
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/** Upstream `class DuckDBListValue`: a LIST value. */
external interface DuckDBListValue {
    /** The list items. */
    val items: Array<DuckDBValue?>

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `class DuckDBArrayValue`: an ARRAY (fixed-size list) value. */
external interface DuckDBArrayValue {
    /** The array items. */
    val items: Array<DuckDBValue?>

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `class DuckDBStructValue`: a STRUCT value. */
external interface DuckDBStructValue {
    /** The struct entries, keyed by field name. */
    val entries: JsAny

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `interface DuckDBMapEntry`: one key/value pair of a MAP value. */
external interface DuckDBMapEntry {
    /** The map key. */
    var key: DuckDBValue

    /** The map value. */
    var value: DuckDBValue
}

/** Upstream `class DuckDBMapValue`: a MAP value. */
external interface DuckDBMapValue {
    /** The map entries. */
    val entries: Array<DuckDBMapEntry>

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `class DuckDBTupleValue`: an unnamed STRUCT value. */
external interface DuckDBTupleValue {
    /** The tuple items, in entry order. */
    val items: Array<DuckDBValue?>

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `class DuckDBUnionValue`: a UNION value with its tag. */
external interface DuckDBUnionValue {
    /** The union member name. */
    val tag: String

    /** The member value. */
    val value: DuckDBValue

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream `class DuckDBVariantValue`: a VARIANT value wrapper. */
external interface DuckDBVariantValue {
    /** The inner value (`null` for the `VARIANT_NULL` tag). */
    val value: DuckDBValue?

    /** The exact inner type when DuckDB decoded one. */
    val type: DuckDBType?

    /** Upstream's `toString`. */
    override fun toString(): String
}

/** Upstream's `listValue(items)`: builds a `DuckDBListValue`. */
fun listValue(items: Array<DuckDBValue?>): DuckDBListValue =
    construct1(duckdbModule.DuckDBListValue, items).unsafeCast<DuckDBListValue>()

/** Upstream's `arrayValue(items)`: builds a `DuckDBArrayValue`. */
fun arrayValue(items: Array<DuckDBValue?>): DuckDBArrayValue =
    construct1(duckdbModule.DuckDBArrayValue, items).unsafeCast<DuckDBArrayValue>()

/** Upstream's `structValue(entries)`: builds a `DuckDBStructValue` from a JS object. */
fun structValue(entries: JsAny): DuckDBStructValue =
    construct1(duckdbModule.DuckDBStructValue, entries).unsafeCast<DuckDBStructValue>()

/** Upstream's `mapValue(entries)`: builds a `DuckDBMapValue`. */
fun mapValue(entries: Array<DuckDBMapEntry>): DuckDBMapValue =
    construct1(duckdbModule.DuckDBMapValue, entries).unsafeCast<DuckDBMapValue>()

/** Upstream's `tupleValue(items)`: builds a `DuckDBTupleValue`. */
fun tupleValue(items: Array<DuckDBValue?>): DuckDBTupleValue =
    construct1(duckdbModule.DuckDBTupleValue, items).unsafeCast<DuckDBTupleValue>()

/** Upstream's `unionValue(tag, value)`: builds a `DuckDBUnionValue`. */
fun unionValue(tag: String, value: DuckDBValue): DuckDBUnionValue =
    construct2(duckdbModule.DuckDBUnionValue, tag.unsafeCast<JsAny>(), value).unsafeCast<DuckDBUnionValue>()

/** Upstream's `variantValue(value, type?)`: builds a `DuckDBVariantValue`. */
fun variantValue(value: DuckDBValue?, type: DuckDBType?): DuckDBVariantValue =
    construct2(duckdbModule.DuckDBVariantValue, value, type).unsafeCast<DuckDBVariantValue>()

/** The static side of upstream `class DuckDBListValue`. */
external interface DuckDBListValueStatics

/** The static side of upstream `class DuckDBArrayValue`. */
external interface DuckDBArrayValueStatics

/** The static side of upstream `class DuckDBStructValue`. */
external interface DuckDBStructValueStatics

/** The static side of upstream `class DuckDBMapValue`. */
external interface DuckDBMapValueStatics

/** The static side of upstream `class DuckDBTupleValue`. */
external interface DuckDBTupleValueStatics

/** The static side of upstream `class DuckDBUnionValue`. */
external interface DuckDBUnionValueStatics

/** The static side of upstream `class DuckDBVariantValue`. */
external interface DuckDBVariantValueStatics
