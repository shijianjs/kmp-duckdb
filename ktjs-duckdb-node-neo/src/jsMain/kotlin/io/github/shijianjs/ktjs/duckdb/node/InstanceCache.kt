package io.github.shijianjs.ktjs.duckdb.node

import kotlin.js.JsAny
import kotlin.js.Promise

/** Upstream `class DuckDBInstanceCache`: the process-wide cache of open instances. */
external interface DuckDBInstanceCache {
    /** Opens or returns the cached instance at `path` (the shared instance when omitted). */
    fun getOrCreateInstance(): Promise<DuckDBInstance>

    /** Opens or returns the cached instance at `path`. */
    fun getOrCreateInstance(path: String): Promise<DuckDBInstance>

    /** Opens or returns the cached instance at `path` with configuration options. */
    fun getOrCreateInstance(path: String, options: JsAny?): Promise<DuckDBInstance>
}

/** The static side of upstream `class DuckDBInstanceCache`. */
external interface DuckDBInstanceCacheStatics {
    /** The process-wide cache singleton. */
    val singleton: DuckDBInstanceCache
}
