package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBValue
import kotlin.js.JsAny

/**
 * Upstream `class DuckDBDataChunkWriter`: buffers rows and emits them as filled
 * [DuckDBDataChunk]s to a sink (usually an [DuckDBAppender]).
 */
external interface DuckDBDataChunkWriter {
    /** How many rows are buffered in the current chunk. */
    val bufferedRowCount: Double

    /** Buffers one row; a chunk is emitted once `rowsPerDataChunk` rows are held. */
    fun appendRow(values: Array<DuckDBValue?>)

    /** Emits the buffered rows as one data chunk. */
    fun flush()
}

/** The static side of upstream `class DuckDBDataChunkWriter`. */
external interface DuckDBDataChunkWriterStatics {
    /** A writer that appends each emitted chunk to `appender`, using its column types. */
    fun forAppender(appender: DuckDBAppender): DuckDBDataChunkWriter

    /** A writer with explicit options (rows per chunk, converter). */
    fun forAppender(appender: DuckDBAppender, options: JsAny): DuckDBDataChunkWriter
}
