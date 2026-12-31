package io.github.shijianjs.ktjs.duckdb.node

/** Upstream `interface DuckDBPreparedStatementCollection`: owns prepared statements to destroy them. */
external interface DuckDBPreparedStatementCollection {
    /** Adds a prepared statement to the collection. */
    fun add(prepared: DuckDBPreparedStatement)
}
