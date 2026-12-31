@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.ipc.metadata

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.CompressionType
import io.github.shijianjs.ktjs.arrow.MetadataVersion
import io.github.shijianjs.ktjs.arrow.MessageHeader
import js.collections.JsMap
import kotlin.js.JsAny
import kotlin.js.JsName

/**
 * Upstream `class Message` (from `ipc/metadata/message.ts`): one IPC message, decoded from or
 * encoded to a FlatBuffer metadata block plus its body.
 */
external class Message {
    /** The message body bytes. */
    var body: ArrowBytes

    /** The message header kind. */
    val type: MessageHeader

    /** The Arrow metadata version the message was written with. */
    val version: MetadataVersion

    /** The header kind (`type`), kept for symmetry with upstream's getter of the same name. */
    val headerType: MessageHeader

    /** The body compression descriptor, or `null` when uncompressed. */
    val compression: BodyCompression?

    /** The body length in bytes. */
    val bodyLength: Double

    /** Message-level key/value metadata. */
    val metadata: JsMap<String, String>

    /** The decoded header: a [Schema][io.github.shijianjs.ktjs.arrow.Schema], [RecordBatch] or [DictionaryBatch]. */
    fun header(): JsAny?

    /** Whether the header is a schema. */
    fun isSchema(): Boolean

    /** Whether the header is a record batch. */
    fun isRecordBatch(): Boolean

    /** Whether the header is a dictionary batch. */
    fun isDictionaryBatch(): Boolean

    /** @param bodyLength the body length in bytes @param version the Arrow metadata version @param headerType the header kind @param header the decoded header @param metadata message-level metadata */
    constructor(
        bodyLength: Double,
        version: MetadataVersion,
        headerType: MessageHeader,
        header: JsAny?,
        metadata: JsMap<String, String>?,
    )
}

/** The static side of upstream `class Message`. */
external interface MessageStatics {
    /** Decodes a [Message] from a JSON representation. */
    fun fromJSON(msg: JsAny, headerType: MessageHeader): Message

    /** Decodes a [Message] from its FlatBuffer bytes. */
    fun decode(buf: JsAny): Message

    /** Encodes a [Message] to its FlatBuffer bytes. */
    fun encode(message: Message): ArrowBytes

    /** Wraps a schema, record batch or dictionary batch header into a [Message]. */
    fun from(header: JsAny, bodyLength: Double?): Message
}

/** Upstream's `Message` class value (statics), exported as `MessageClass` because Kotlin forbids a value and a class with the same name. */
@JsName("Message")
external val MessageClass: MessageStatics

/** Upstream `class RecordBatch` (metadata): the header of a record-batch message. */
external interface MetadataRecordBatch {
    /** The field nodes of the batch. */
    val nodes: Array<FieldNode>

    /** The number of rows. */
    val length: Double

    /** The buffer regions of the body. */
    val buffers: Array<BufferRegion>

    /** The body compression descriptor, or `null`. */
    val compression: BodyCompression?

    /** The variadic buffer counts of view types. */
    val variadicBufferCounts: Array<Double>

    /** Batch-level key/value metadata. */
    val metadata: JsMap<String, String>
}

/** Upstream `class DictionaryBatch` (metadata): the header of a dictionary-batch message. */
external interface DictionaryBatch {
    /** The dictionary id. */
    val id: Double

    /** The dictionary values, as a record batch. */
    val data: MetadataRecordBatch

    /** Whether this batch is a delta appended to an earlier dictionary. */
    val isDelta: Boolean

    /** The number of dictionary entries. */
    val length: Double

    /** The field nodes of the batch. */
    val nodes: Array<FieldNode>

    /** The buffer regions of the body. */
    val buffers: Array<BufferRegion>
}

/** Upstream `class BufferRegion` (metadata): one buffer's offset and length in the message body. */
external interface BufferRegion {
    /** Byte offset into the body. */
    var offset: Double

    /** Byte length of the buffer. */
    var length: Double
}

/** Upstream `class FieldNode` (metadata): the length and null count of one field. */
external interface FieldNode {
    /** The number of values in the field. */
    var length: Double

    /** The number of null values in the field. */
    var nullCount: Double
}

/** Upstream `class BodyCompression` (metadata): how a message body's buffers were compressed. */
external interface BodyCompression {
    /** The compression codec. */
    var type: CompressionType

    /** The compression method (only `BUFFER` exists today). */
    var method: JsAny
}
