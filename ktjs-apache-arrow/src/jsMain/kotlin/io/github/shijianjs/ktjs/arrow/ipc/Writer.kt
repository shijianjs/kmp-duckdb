@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.ipc

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.CompressionType
import io.github.shijianjs.ktjs.arrow.RecordBatch
import io.github.shijianjs.ktjs.arrow.Schema
import io.github.shijianjs.ktjs.arrow.Table
import io.github.shijianjs.ktjs.arrow.io.ReadableInterop
import io.github.shijianjs.ktjs.arrow.io.ReadableDOMStreamOptions
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.Promise

/** Upstream `interface RecordBatchStreamWriterOptions`: options for the IPC writers. */
external interface RecordBatchStreamWriterOptions {
    /** Whether the sink auto-destroys when done. */
    var autoDestroy: Boolean?

    /** Whether to emit the pre-0.15.0 IPC message framing (4-byte metadata length). */
    var writeLegacyIpcFormat: Boolean?

    /** The codec to compress record-batch bodies with, or `null` for none. */
    var compressionType: CompressionType?
}

/**
 * Upstream `class RecordBatchWriter`: the common base of the IPC writers.
 *
 * Concrete writers are [RecordBatchStreamWriter], [RecordBatchFileWriter] and
 * [RecordBatchJSONWriter]; the JSON writer emits Arrow's JSON representation instead of bytes.
 */
external open class RecordBatchWriter : ReadableInterop<ArrowBytes> {
    /** @param options writer options; omitted means upstream defaults */
    constructor()

    /** @param options writer options */
    constructor(options: RecordBatchStreamWriterOptions)

    /** Drains the written IPC bytes synchronously (`sync` must be `true`). */
    @JsName("toString")
    fun toStringSync(sync: Boolean): String

    /** Drains the written IPC bytes as a promise of its text. */
    @JsName("toString")
    fun toStringAsync(): Promise<String>

    /** Drains the written IPC bytes synchronously (`sync` must be `true`). */
    @JsName("toUint8Array")
    fun toUint8ArraySync(sync: Boolean): ArrowBytes

    /** Drains the written IPC bytes. */
    @JsName("toUint8Array")
    fun toUint8ArrayAsync(): Promise<ArrowBytes>

    /** Writes a table or an iterable of batches; returns `this` synchronously or a promise asynchronously. */
    fun writeAll(input: JsAny): JsAny

    /** Completes once the writer is closed. */
    val closed: Promise<Unit>

    /** Returns the DOM stream of written bytes. */
    override fun toDOMStream(options: ReadableDOMStreamOptions?): JsAny

    /** Returns the Node stream of written bytes. */
    override fun toNodeStream(options: JsAny?): JsAny

    /** Closes the writer, writing the footer for file containers. */
    fun close(): Unit

    /** Aborts the writer. */
    fun abort(reason: JsAny?): Unit

    /** Finishes the writer. */
    fun finish(): RecordBatchWriter

    /** Resets the writer, optionally with a new sink and schema. */
    fun reset(sink: JsAny?, schema: Schema?): RecordBatchWriter

    /** Writes a table, a batch, or an iterable of batches. */
    fun write(payload: JsAny?): Unit

    /** The writable-stream `write(chunk, controller)` form. */
    fun write(chunk: RecordBatch, controller: JsAny): Unit
}

/** Upstream `class RecordBatchStreamWriter`: writes the IPC stream container. */
external open class RecordBatchStreamWriter : RecordBatchWriter {
    /** @param options writer options; omitted means upstream defaults */
    constructor()

    /** @param options writer options */
    constructor(options: RecordBatchStreamWriterOptions)

    /** Writes a table or batches and returns the writer (sync form). */
    @JsName("writeAll")
    fun writeAllSync(input: Table, options: RecordBatchStreamWriterOptions?): RecordBatchStreamWriter

    /** Writes async batches and returns a promise of the writer. */
    @JsName("writeAll")
    fun writeAllAsync(input: JsAny, options: RecordBatchStreamWriterOptions?): Promise<RecordBatchStreamWriter>
}

/** Upstream `class RecordBatchFileWriter`: writes the IPC file container. */
external open class RecordBatchFileWriter : RecordBatchWriter {
    /** @param options writer options; omitted means upstream defaults */
    constructor()

    /** @param options writer options */
    constructor(options: RecordBatchStreamWriterOptions)

    /** Writes a table or batches and returns the writer (sync form). */
    @JsName("writeAll")
    fun writeAllSync(input: Table, options: RecordBatchStreamWriterOptions?): RecordBatchFileWriter

    /** Writes async batches and returns a promise of the writer. */
    @JsName("writeAll")
    fun writeAllAsync(input: JsAny, options: RecordBatchStreamWriterOptions?): Promise<RecordBatchFileWriter>
}

/** Upstream `class RecordBatchJSONWriter`: writes Arrow's JSON representation. */
external class RecordBatchJSONWriter : RecordBatchWriter {
    constructor()

    /** Writes a table or batches and returns the writer (sync form). */
    @JsName("writeAll")
    fun writeAllSync(input: Table): RecordBatchJSONWriter

    /** Writes async batches and returns a promise of the writer. */
    @JsName("writeAll")
    fun writeAllAsync(input: JsAny): Promise<RecordBatchJSONWriter>
}

/**
 * Upstream's static `RecordBatchStreamWriter`, `RecordBatchFileWriter` and `RecordBatchJSONWriter`
 * class values; Kotlin cannot name them the same as the classes above, so they live here.
 */
@JsName("RecordBatchStreamWriter")
external val RecordBatchStreamWriterClass: RecordBatchWriterStatics

/** The static side of upstream `class RecordBatchFileWriter`. */
@JsName("RecordBatchFileWriter")
external val RecordBatchFileWriterClass: RecordBatchWriterStatics

/** The static side of upstream `class RecordBatchJSONWriter`. */
@JsName("RecordBatchJSONWriter")
external val RecordBatchJSONWriterClass: RecordBatchWriterStatics

/** The static side shared by the concrete IPC writers. */
external interface RecordBatchWriterStatics {
    /** Writes `input` (a table, sync/async batches) into a new writer of this kind. */
    fun writeAll(input: JsAny, options: RecordBatchStreamWriterOptions?): JsAny
}
