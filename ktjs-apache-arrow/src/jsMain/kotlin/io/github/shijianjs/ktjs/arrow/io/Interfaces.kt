@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.io

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.ArrowTypedArray
import kotlin.js.JsAny
import kotlin.js.Promise

/**
 * Upstream `type ArrowJSONLike`: the JSON representation of an Arrow stream, with a `schema` and
 * optional `batches` / `dictionaries`.
 */
external interface ArrowJSONLike {
    /** The JSON schema object. */
    var schema: JsAny

    /** The JSON record batches, if any. */
    var batches: Array<JsAny>?

    /** The JSON dictionary batches, if any. */
    var dictionaries: Array<JsAny>?
}

/** Upstream `type ReadableDOMStreamOptions`: options for `toDOMStream`. */
external interface ReadableDOMStreamOptions {
    /** `'bytes'`, or `undefined` for the default stream strategy. */
    var type: String?

    /** How many bytes to pre-allocate for a byte stream. */
    var autoAllocateChunkSize: Double?

    /** The stream's high-water mark. */
    var highWaterMark: Double?
}

/** Upstream `class ArrowJSON`: wraps an [ArrowJSONLike] and defaults the optional arrays. */
external class ArrowJSON(_json: ArrowJSONLike) {
    /** The JSON schema object. */
    val schema: JsAny

    /** The JSON record batches. */
    val batches: Array<JsAny>

    /** The JSON dictionary batches. */
    val dictionaries: Array<JsAny>
}

/** Upstream `interface Readable<T>`: the pull half of the async byte streams. */
external interface Readable<T> {
    /** Whether the stream is closed. */
    val closed: Promise<Unit>

    /** Cancels the stream. */
    fun cancel(reason: JsAny?): Promise<Unit>

    /** Reads up to `size` elements. */
    fun read(size: Double?): Promise<T?>

    /** Peeks up to `size` elements without consuming them. */
    fun peek(size: Double?): Promise<T?>

    /** Throws `value` into the stream. */
    fun throwJs(value: JsAny?): Promise<JsAny>

    /** Signals completion of the stream. */
    fun returnJs(value: JsAny?): Promise<JsAny>

    /** Reads the next element. */
    fun next(size: Double?): Promise<JsAny>
}

/** Upstream `interface Writable<T>`: the push half of the async byte streams. */
external interface Writable<T> {
    /** Completes once the stream is closed. */
    val closed: Promise<Unit>

    /** Closes the stream. */
    fun close(): Unit

    /** Writes `chunk`. */
    fun write(chunk: T): Unit

    /** Aborts the stream with `reason`. */
    fun abort(reason: JsAny?): Unit
}

/** Upstream `interface ReadableWritable<TReadable, TWritable>`. */
external interface ReadableWritable<TReadable, TWritable> : Readable<TReadable>, Writable<TWritable> {
    /** Returns the DOM stream over this source. */
    fun toDOMStream(options: ReadableDOMStreamOptions?): JsAny

    /** Returns the Node stream over this source. */
    fun toNodeStream(options: JsAny?): JsAny
}

/**
 * Upstream `abstract class ReadableInterop<T>`: the DOM / Node stream adapters shared by the
 * readers, writers and queues.
 */
external open class ReadableInterop<T> {
    /** Returns the DOM stream over this source. */
    open fun toDOMStream(options: ReadableDOMStreamOptions?): JsAny

    /** Returns the Node stream over this source. */
    open fun toNodeStream(options: JsAny?): JsAny

    /** Splits the source into two DOM streams. */
    fun tee(): Array<JsAny>

    /** Pipes into a Node writable stream. */
    fun pipe(writable: JsAny, options: JsAny?): JsAny

    /** Pipes into a DOM writable stream. */
    fun pipeTo(writable: JsAny, options: JsAny?): Promise<Unit>

    /** Pipes through a DOM transform stream pair. */
    fun pipeThrough(duplex: JsAny, options: JsAny?): JsAny
}

/** Upstream `type ArrayBufferViewInput`: the binary chunks the byte streams can be built from. */
typealias ArrayBufferViewInput = ArrowTypedArray

/** Upstream `type Uint8Array` re-exported for the stream signatures. */
typealias StreamBytes = ArrowBytes
