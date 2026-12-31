package io.github.shijianjs.ktjs.duckdb.node

/** Upstream `class DuckDBClientContext`: one connection's client context, shared with functions. */
external interface DuckDBClientContext {
    /** The id of the connection that owns this context. */
    val connectionId: Double
}
