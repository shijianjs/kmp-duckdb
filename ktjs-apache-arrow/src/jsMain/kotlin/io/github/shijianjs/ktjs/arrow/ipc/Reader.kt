@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.ipc

import io.github.shijianjs.ktjs.arrow.RecordBatch
import io.github.shijianjs.ktjs.arrow.Schema
import io.github.shijianjs.ktjs.arrow.Vector
import io.github.shijianjs.ktjs.arrow.io.ReadableInterop
import js.collections.JsMap
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.Promise

/**
 * Upstream `class RecordBatchReader`: the common base of the sync and async record-batch readers.
 *
 * Construct one through the statics on [RecordBatchReaderClass] (`from`, `readAll`); the concrete
 * subclass tells whether reading is synchronous or asynchronous.
 */
external open class RecordBatchReader : ReadableInterop<JsAny> {
    /** Whether the source has been fully consumed. */
    val closed: Boolean

    /** The schema of the batches. */
    val schema: Schema

    /** Whether the underlying stream auto-destroys when done. */
    val autoDestroy: Boolean

    /** The dictionaries read so far, keyed by dictionary id. */
    val dictionaries: JsMap<Double, Vector<JsAny>>

    /** The number of dictionaries. */
    val numDictionaries: Double

    /** The number of record batches, for file readers. */
    val numRecordBatches: Double

    /** The file footer, for file readers; `null` for stream readers. */
    val footer: JsAny?

    /** Whether this reader is synchronous. */
    fun isSync(): Boolean

    /** Whether this reader is asynchronous. */
    fun isAsync(): Boolean

    /** Whether this reader reads a file container. */
    fun isFile(): Boolean

    /** Whether this reader reads a stream container. */
    fun isStream(): Boolean

    /** Reads the next batch: an iterator result synchronously, or a promise of one asynchronously. */
    fun next(): JsAny

    /** Throws `value` into the reader. */
    fun throwJs(value: JsAny?): JsAny

    /** Signals the end of iteration. */
    fun returnJs(value: JsAny?): JsAny

    /** Cancels the read; synchronous or a promise depending on the reader. */
    fun cancel(): JsAny?

    /** Resets the reader, optionally with a new schema. */
    fun reset(schema: Schema?): RecordBatchReader

    /** Opens the reader; synchronous or a promise depending on the reader. */
    fun open(options: JsAny?): JsAny

    /** Reads one record batch by index (file readers); synchronous or a promise depending on the reader. */
    fun readRecordBatch(index: Double): JsAny?
}

/** Upstream `class RecordBatchStreamReader`: a synchronous stream reader. */
external open class RecordBatchStreamReader : RecordBatchReader {
    /** Reads every remaining batch into an array. */
    fun readAll(): Array<RecordBatch>
}

/** Upstream `class AsyncRecordBatchStreamReader`: an asynchronous stream reader. */
external open class AsyncRecordBatchStreamReader : RecordBatchReader {
    /** Reads every remaining batch. */
    fun readAll(): Promise<Array<RecordBatch>>
}

/** Upstream `class RecordBatchFileReader`: a synchronous file reader. */
external open class RecordBatchFileReader : RecordBatchStreamReader

/** Upstream `class AsyncRecordBatchFileReader`: an asynchronous file reader. */
external open class AsyncRecordBatchFileReader : AsyncRecordBatchStreamReader

/** The static side of upstream `class RecordBatchReader`. */
external interface RecordBatchReaderStatics {
    /** Wraps any supported source (JSON, bytes, Promise of bytes, DOM/Node stream, file handle). */
    fun from(source: JsAny): JsAny

    /** Reads every batch from `source`. */
    fun readAll(source: JsAny): JsAny

    /** A Node duplex stream of record batches. */
    fun throughNode(options: JsAny?): JsAny

    /** A DOM stream pair of record batches. */
    fun throughDOM(writableStrategy: JsAny?, readableStrategy: JsAny?): JsAny
}

/** Upstream's `RecordBatchReader` class value (statics). */
@JsName("RecordBatchReader")
external val RecordBatchReaderClass: RecordBatchReaderStatics
