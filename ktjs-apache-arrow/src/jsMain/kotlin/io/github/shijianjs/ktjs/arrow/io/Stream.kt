@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.io

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import kotlin.js.JsAny
import kotlin.js.JsName
import kotlin.js.Promise

/** Upstream `interface IteratorResult` (the JS built-in shape). */
external interface IteratorResult {
    /** Whether the iterator is done. */
    val done: Boolean

    /** The value produced, if any. */
    val value: JsAny?
}

/**
 * Upstream `class AsyncByteQueue`: buffers binary chunks for a writer and hands them back
 * synchronously or asynchronously.
 */
external open class AsyncByteQueue : ReadableInterop<ArrowBytes> {
    constructor()

    /** Queues one chunk. */
    fun write(value: JsAny): Unit

    /** Drains the queue synchronously (`sync` must be `true`). */
    @JsName("toString")
    fun toStringSync(sync: Boolean): String

    /** Drains the queue as a promise of its text. */
    @JsName("toString")
    fun toStringAsync(): Promise<String>

    /** Drains the queue synchronously (`sync` must be `true`). */
    @JsName("toUint8Array")
    fun toUint8ArraySync(sync: Boolean): ArrowBytes

    /** Drains the queue as a promise of its bytes. */
    @JsName("toUint8Array")
    fun toUint8ArrayAsync(): Promise<ArrowBytes>
}

/**
 * Upstream `class ByteStream`: a synchronous pull stream over a fixed set of chunks.
 *
 * It is an `IterableIterator<Uint8Array>`; Kotlin exposes `next` / `read` / `peek` directly.
 */
external open class ByteStream(source: JsAny?) {
    /** The next chunk, or `null` when the source is exhausted. */
    fun next(value: JsAny?): IteratorResult

    /** Throws `value` into the source. */
    fun throwJs(value: JsAny?): JsAny

    /** Signals the end of the iteration. */
    fun returnJs(value: JsAny?): JsAny

    /** Peeks up to `size` bytes without consuming them. */
    fun peek(size: Double?): ArrowBytes?

    /** Reads up to `size` bytes. */
    fun read(size: Double?): ArrowBytes?
}

/**
 * Upstream `class AsyncByteStream`: the asynchronous counterpart of [ByteStream].
 */
external open class AsyncByteStream(source: JsAny?) {
    /** The next chunk as a promise of the iterator result. */
    fun next(value: JsAny?): Promise<IteratorResult>

    /** Throws `value` into the source. */
    fun throwJs(value: JsAny?): Promise<JsAny>

    /** Signals the end of the iteration. */
    fun returnJs(value: JsAny?): Promise<JsAny>

    /** Whether the stream is closed. */
    val closed: Promise<Unit>

    /** Cancels the stream. */
    fun cancel(reason: JsAny?): Promise<Unit>

    /** Peeks up to `size` bytes without consuming them. */
    fun peek(size: Double?): Promise<ArrowBytes?>

    /** Reads up to `size` bytes. */
    fun read(size: Double?): Promise<ArrowBytes?>
}
