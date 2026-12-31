@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow

import kotlin.js.JsAny

/*
 * Top-level factory functions of `apache-arrow`. `Builder` / `makeBuilder` live in `Builder.kt`,
 * mirroring upstream's `builder.ts`.
 */

/** Upstream's `vectorFromArray(values, type?)`: builds a vector from a JS array (or typed array). */
external fun vectorFromArray(values: JsAny, type: DataType?): Vector<JsAny>

/** Upstream's `tableFromJSON(array)`: builds a table from an array of plain JS row objects. */
external fun tableFromJSON(array: Array<JsAny>): Table
