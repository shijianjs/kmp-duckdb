@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow

import kotlin.js.JsName

/**
 * Upstream's `util` namespace, limited to the type comparison helpers that the wrapper exposes.
 *
 * Upstream only exports `compareSchemas` / `compareFields` / `compareTypes` under `util` (they live
 * in `visitor/typecomparator.ts`); the rest of the `util` namespace is explicitly out of scope, see
 * `docs/development/arrow-coverage.md`.
 */
external interface ArrowUtil {
    /** Whether `schema` equals `other` (fields, order, nullability, metadata). */
    fun compareSchemas(schema: Schema, other: Schema?): Boolean

    /** Whether `field` equals `other`. */
    fun compareFields(field: Field, other: Field?): Boolean

    /** Whether `type` equals `other`. */
    fun compareTypes(type: DataType, other: DataType?): Boolean
}

/** Upstream's `util` namespace value. */
@JsName("util")
external val arrowUtil: ArrowUtil
