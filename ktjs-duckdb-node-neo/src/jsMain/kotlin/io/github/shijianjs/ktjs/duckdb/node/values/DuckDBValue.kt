package io.github.shijianjs.ktjs.duckdb.node.values

import kotlin.js.JsAny
import kotlin.js.unsafeCast

/**
 * Upstream `DuckDBValue`: one DuckDB value — a JS primitive (`null`, `boolean`, `number`, `bigint`,
 * `string`) or one of the wrapper interfaces in this package.
 */
typealias DuckDBValue = JsAny

/** JavaScript `bigint`, the numeric type of DuckDB's 64/128-bit integers and microsecond fields. */
external interface JsBigInt

/** Builds a JS `bigint` from a JS number (safe up to 2^53). */
fun jsBigInt(value: Double): JsBigInt = js("BigInt(value)").unsafeCast<JsBigInt>()

/** Builds a JS `bigint` from a decimal string, for values beyond 2^53. */
fun jsBigInt(value: String): JsBigInt = js("BigInt(value)").unsafeCast<JsBigInt>()
