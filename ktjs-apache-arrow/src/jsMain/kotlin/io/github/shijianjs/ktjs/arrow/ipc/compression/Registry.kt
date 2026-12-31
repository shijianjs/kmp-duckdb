@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.ipc.compression

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.CompressionType
import kotlin.js.JsName

/** Upstream `interface Codec`: a compression codec registered for an IPC [CompressionType]. */
external interface Codec {
    /** Compresses `data`; a decode-only codec omits this method. */
    fun encode(data: ArrowBytes): ArrowBytes

    /** Decompresses `data`; an encode-only codec omits this method. */
    fun decode(data: ArrowBytes): ArrowBytes
}

/** Upstream's `_CompressionRegistry`: the process-wide map from codec type to [Codec]. */
external interface CompressionRegistry {
    /** Registers `codec` for `compression`. */
    fun set(compression: CompressionType, codec: Codec)

    /** The codec registered for `compression`, or `null`. */
    fun get(compression: CompressionType): Codec?
}

/** Upstream's `compressionRegistry`: register LZ4 / ZSTD codecs here before reading or writing compressed IPC. */
@JsName("compressionRegistry")
external val compressionRegistry: CompressionRegistry
