package io.github.shijianjs.ktjs.duckdb.node

import kotlin.js.Promise
import kotlin.js.unsafeCast

/**
 * Upstream `class DuckDBPendingResult`: a query running as background tasks.
 *
 * Obtain one from [DuckDBConnection.start] / [DuckDBConnection.startStream], drive it with
 * [runTask] / [runAllTasks], then read the result with [getResult] or one of the `read*` methods.
 */
external interface DuckDBPendingResult {
    /** Destroys the pending result synchronously. */
    fun closeSync(): Unit

    /** Runs one task step and reports the new state. */
    fun runTask(): DuckDBPendingResultState

    /** Runs every remaining task step. */
    fun runAllTasks(): Promise<Unit>

    /** Waits for and returns the result. */
    fun getResult(): Promise<DuckDBResult>

    /** Reads the result as chunks on demand. */
    fun read(): Promise<DuckDBResultReader>

    /** Reads the whole result into a reader. */
    fun readAll(): Promise<DuckDBResultReader>

    /** Reads at least `targetRowCount` rows into a reader. */
    fun readUntil(targetRowCount: Double): Promise<DuckDBResultReader>
}

/** Upstream `enum DuckDBPendingResultState`. */
sealed external interface DuckDBPendingResultState

/** Wraps a numeric value coming from JavaScript. Prefer the constants in [PendingResultStates]. */
fun DuckDBPendingResultState(value: Double): DuckDBPendingResultState = value.unsafeCast<DuckDBPendingResultState>()

/** Every literal of [DuckDBPendingResultState]. */
object PendingResultStates {
    /** The result is ready to read. */
    val RESULT_READY: DuckDBPendingResultState get() = DuckDBPendingResultState(0.0)

    /** More tasks remain before the result is ready. */
    val RESULT_NOT_READY: DuckDBPendingResultState get() = DuckDBPendingResultState(1.0)

    /** No background tasks were started. */
    val NO_TASKS_AVAILABLE: DuckDBPendingResultState get() = DuckDBPendingResultState(3.0)
}
