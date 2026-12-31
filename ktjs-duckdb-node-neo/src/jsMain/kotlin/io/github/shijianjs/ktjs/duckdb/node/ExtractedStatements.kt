package io.github.shijianjs.ktjs.duckdb.node

import kotlin.js.Promise

/** Upstream `class DuckDBExtractedStatements`: statements extracted from one SQL string. */
external interface DuckDBExtractedStatements {
    /** The number of extracted statements. */
    val count: Double

    /** Prepares the statement at `index`. */
    fun prepare(index: Double): Promise<DuckDBPreparedStatement>
}
