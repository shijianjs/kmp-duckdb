@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.ipc

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.MessageHeader
import io.github.shijianjs.ktjs.arrow.Schema
import io.github.shijianjs.ktjs.arrow.ipc.metadata.Message
import kotlin.js.JsAny
import kotlin.js.Promise

/** Upstream `class MessageReader`: synchronously reads [Message]s from a byte source. */
external open class MessageReader(source: JsAny) {
    /** Reads the next message as an iterator result. */
    fun next(): JsAny

    /** Throws `value` into the reader. */
    fun throwJs(value: JsAny?): JsAny

    /** Signals the end of iteration. */
    fun returnJs(value: JsAny?): JsAny

    /** Reads the next message, optionally requiring `type`. */
    fun readMessage(type: MessageHeader?): Message?

    /** Reads a message body of `bodyLength` bytes. */
    fun readMessageBody(bodyLength: Double): ArrowBytes

    /** Reads the schema message, optionally throwing when there is none. */
    fun readSchema(throwIfNull: Boolean?): Schema?
}

/** Upstream `class AsyncMessageReader`: asynchronously reads [Message]s from a byte source or file handle. */
external open class AsyncMessageReader {
    /** @param source a byte source (async iterable, readable stream, …) */
    constructor(source: JsAny)

    /** @param file a `FileHandle` @param byteLength the file length */
    constructor(file: JsAny, byteLength: Double)

    /** Reads the next message as a promise of the iterator result. */
    fun next(): Promise<JsAny>

    /** Throws `value` into the reader. */
    fun throwJs(value: JsAny?): Promise<JsAny>

    /** Signals the end of iteration. */
    fun returnJs(value: JsAny?): Promise<JsAny>

    /** Reads the next message, optionally requiring `type`. */
    fun readMessage(type: MessageHeader?): Promise<Message?>

    /** Reads a message body of `bodyLength` bytes. */
    fun readMessageBody(bodyLength: Double): Promise<ArrowBytes>

    /** Reads the schema message, optionally throwing when there is none. */
    fun readSchema(throwIfNull: Boolean?): Promise<Schema?>
}

/** Upstream `class JSONMessageReader`: reads [Message]s from Arrow's JSON representation. */
external class JSONMessageReader(source: JsAny) : MessageReader
