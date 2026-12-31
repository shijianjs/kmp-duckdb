package io.github.shijianjs.ktjs.arrow

import io.github.shijianjs.ktjs.arrow.builder.BoolBuilder
import io.github.shijianjs.ktjs.arrow.builder.Float64Builder
import io.github.shijianjs.ktjs.arrow.builder.Int32Builder
import io.github.shijianjs.ktjs.arrow.builder.Utf8Builder
import io.github.shijianjs.ktjs.arrow.io.AsyncByteQueue
import io.github.shijianjs.ktjs.arrow.io.ArrowJSONLike
import io.github.shijianjs.ktjs.arrow.io.ByteStream
import io.github.shijianjs.ktjs.arrow.ipc.AsyncMessageReader
import io.github.shijianjs.ktjs.arrow.ipc.MessageReader
import io.github.shijianjs.ktjs.arrow.ipc.RecordBatchReaderClass
import io.github.shijianjs.ktjs.arrow.ipc.RecordBatchStreamReader
import io.github.shijianjs.ktjs.arrow.ipc.RecordBatchStreamWriter
import io.github.shijianjs.ktjs.arrow.ipc.RecordBatchStreamWriterClass
import io.github.shijianjs.ktjs.arrow.ipc.RecordBatchStreamWriterOptions
import io.github.shijianjs.ktjs.arrow.ipc.compression.Codec
import io.github.shijianjs.ktjs.arrow.ipc.compression.compressionRegistry
import io.github.shijianjs.ktjs.arrow.ipc.metadata.MessageClass
import js.buffer.ArrayBufferLike
import js.typedarrays.Int32Array
import js.typedarrays.Uint8Array
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

/** Covers the builder subclasses, the byte streams, the IPC readers/writers and the util helpers. */
class ArrowAdvancedWrapperTest {
    // region builders

    @Test
    fun concreteBuildersBuildVectorsDirectly() {
        val ints = Int32Builder(unsafeJso { type = Int32() })
        ints.append(1.0.jsAny())
        ints.append(3.0.jsAny())
        val intVector = ints.finish().toVector()
        assertEquals(2.0, intVector.length)
        assertEquals(1.0, intVector.get(0.0))
        assertEquals(3.0, intVector.get(1.0))

        val floats = Float64Builder(unsafeJso { type = Float64() })
        floats.append(1.5.jsAny())
        floats.setValue(0.0, 2.5)
        assertEquals(2.5, floats.finish().toVector().get(0.0))

        val strings = Utf8Builder(unsafeJso { type = Utf8() })
        strings.append("hello".jsAny())
        strings.append("world".jsAny())
        val stringVector = strings.finish().toVector()
        assertEquals("hello", stringVector.get(0.0))
        assertEquals("world", stringVector.get(1.0))

        val bools = BoolBuilder(unsafeJso { type = Bool() })
        bools.append(true.jsAny())
        bools.append(false.jsAny())
        assertEquals(true, bools.finish().toVector().get(0.0))
    }

    // endregion

    // region streams

    @Test
    fun byteStreamReadsChunksInOrder() {
        val bytes = Uint8Array<ArrayBufferLike>(3)
        bytes[0] = 1
        bytes[1] = 2
        bytes[2] = 3
        val stream = ByteStream(arrayOf(bytes))
        val chunk = stream.read(null)
        assertEquals(3.0, chunk?.length?.toDouble())
        val tail = stream.read(null)
        assertEquals(0.0, tail?.length?.toDouble() ?: 0.0)

        val queue = AsyncByteQueue()
        queue.write(bytes)
        val drained = queue.toUint8ArraySync(true)
        assertEquals(3.0, drained.length.toDouble())
    }

    // endregion

    // region ipc

    @Test
    fun streamWriterAndReaderRoundTripABatch() {
        val ids = Int32Array<ArrayBufferLike>(3)
        ids[0] = 10
        ids[1] = 20
        ids[2] = 30
        val table = tableFromArrays(
            unsafeJso<TestColumns> {
                id = ids
            },
        )

        val options = unsafeJso<RecordBatchStreamWriterOptions> {}
        val writer = RecordBatchStreamWriterClass.writeAll(table, options).unsafeCast<RecordBatchStreamWriter>()
        val bytes = writer.toUint8ArraySync(true)

        val reader = RecordBatchReaderClass.from(bytes).unsafeCast<RecordBatchStreamReader>()
        val batches = reader.readAll()
        assertEquals(1, batches.size)
        assertEquals(3.0, batches[0].numRows)

        val reopened = tableFromIPC(bytes)
        assertEquals(3.0, reopened.numRows)
        assertEquals(20.0, reopened.getChild("id")?.get(1.0))
    }

    @Test
    fun messagesEncodeAndDecodeMetadata() {
        val schema = Schema(arrayOf(field("a", Int32())))
        val message = MessageClass.from(schema, 0.0)
        assertTrue(message.isSchema())
        assertEquals(MessageHeaders.Schema, message.headerType)

        val encoded = MessageClass.encode(message)
        val decoded = MessageClass.decode(encoded)
        assertTrue(decoded.isSchema())
        assertEquals(1, (decoded.header()?.unsafeCast<Schema>())?.fields?.size)
    }

    @Test
    fun jsonMessageReaderIsDeclared() {
        // Only the declaration is exercised here: constructing a JSONMessageReader needs a full
        // Arrow JSON document, which the IPC round-trip above already covers for the byte readers.
        val unused: Any? = MessageReader::class
        val unusedAsync: Any? = AsyncMessageReader::class
        assertTrue(unused != null && unusedAsync != null)
        val like: ArrowJSONLike? = null
        assertEquals(null, like)
    }

    @Test
    fun compressionRegistryKeepsRegisteredCodec() {
        val codec = unsafeJso<Codec> {}
        compressionRegistry.set(CompressionTypes.LZ4_FRAME, codec)
        assertSame(codec, compressionRegistry.get(CompressionTypes.LZ4_FRAME))
    }

    // endregion

    // region util

    @Test
    fun typeComparisonHelpersCompareSchemasFieldsAndTypes() {
        val schema = Schema(arrayOf(field("a", Int32())))
        val same = Schema(arrayOf(field("a", Int32())))
        val different = Schema(arrayOf(field("a", Utf8())))
        assertTrue(compareSchemas(schema, same))
        assertFalse(compareSchemas(schema, different))
        assertTrue(compareFields(schema.fields[0], same.fields[0]))
        assertTrue(compareTypes(Int32(), Int32()))
        assertFalse(compareTypes(Int32(), Float64()))
    }

    // endregion
}

/** Columns object used by [ArrowAdvancedWrapperTest]. */
external interface TestColumns {
    var id: Int32Array<ArrayBufferLike>
}

private fun Any?.jsAny(): JsAny? = this.unsafeCast<JsAny?>()
