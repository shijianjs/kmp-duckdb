@file:JsModule("apache-arrow")

package io.github.shijianjs.ktjs.arrow.builder

import io.github.shijianjs.ktjs.arrow.ArrowBytes
import io.github.shijianjs.ktjs.arrow.Builder
import io.github.shijianjs.ktjs.arrow.BuilderOptions
import io.github.shijianjs.ktjs.arrow.VariableWidthBuilder
import kotlin.js.JsAny
import kotlin.js.JsName

/** Upstream `class Utf8Builder`: builds UTF-8 string columns. */
external class Utf8Builder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Writes a string at `index`. */
    fun setValue(index: Double, value: String): Unit
}

/** Upstream `class LargeUtf8Builder`: builds 64-bit offset UTF-8 string columns. */
external class LargeUtf8Builder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Writes a string at `index`. */
    fun setValue(index: Double, value: String): Unit
}

/** Upstream `class BinaryBuilder`: builds binary columns. */
external class BinaryBuilder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Writes a byte array at `index`. */
    fun setValue(index: Double, value: ArrowBytes): Unit
}

/** Upstream `class LargeBinaryBuilder`: builds 64-bit offset binary columns. */
external class LargeBinaryBuilder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Writes a byte array at `index`. */
    fun setValue(index: Double, value: ArrowBytes): Unit
}

/** Upstream `class BinaryViewBuilder`: builds `BinaryView` / `Utf8View` columns. */
external open class BinaryViewBuilder(opts: BuilderOptions) : Builder {
    /** Writes a byte array at `index`. */
    open fun setValue(index: Double, value: ArrowBytes): BinaryViewBuilder
}

/** Upstream `class Utf8ViewBuilder`: builds `Utf8View` columns. */
external class Utf8ViewBuilder(opts: BuilderOptions) : BinaryViewBuilder {
    /** Writes a string at `index`. */
    fun setValue(index: Double, value: String): Utf8ViewBuilder
}

/** Upstream `class ListBuilder`: builds list columns. */
external open class ListBuilder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `class LargeListBuilder`: builds 64-bit offset list columns. */
external open class LargeListBuilder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `class FixedSizeListBuilder`: builds fixed-size list columns. */
external class FixedSizeListBuilder(opts: BuilderOptions) : Builder {
    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `class MapBuilder`: builds map columns. */
external class MapBuilder(opts: BuilderOptions) : VariableWidthBuilder {
    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `class StructBuilder`: builds struct columns. */
external class StructBuilder(opts: BuilderOptions) : Builder {
    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `interface UnionBuilderOptions`: [BuilderOptions] plus the child-type-id chooser. */
external interface UnionBuilderOptions : BuilderOptions {
    /** Picks the child type id for a value; upstream infers it from the JS value when omitted. */
    var valueToChildTypeId: JsAny?
}

/** Upstream `abstract class UnionBuilder`: the base of the union builders. */
external open class UnionBuilder(options: UnionBuilderOptions) : Builder {
    /** Maps each type id to the index of the child that owns it. */
    val typeIdToChildIndex: JsAny

    /** Appends a value, optionally naming the child type id. */
    fun append(value: JsAny?, childTypeId: Double?): UnionBuilder

    /** Writes a value at `index`, optionally naming the child type id. */
    fun set(index: Double, value: JsAny?, childTypeId: Double?): UnionBuilder

    /** Adds a child builder and returns its index. */
    @JsName("addChild")
    fun addChildIndex(child: Builder, name: String?): Double
}

/** Upstream `class SparseUnionBuilder`: builds sparse union columns. */
external class SparseUnionBuilder(options: UnionBuilderOptions) : UnionBuilder

/** Upstream `class DenseUnionBuilder`: builds dense union columns. */
external class DenseUnionBuilder(options: UnionBuilderOptions) : UnionBuilder

/** Upstream `interface DictionaryBuilderOptions`: [BuilderOptions] plus the hash function. */
external interface DictionaryBuilderOptions : BuilderOptions {
    /** Hashes dictionary values into keys; upstream uses `String(x)` when omitted. */
    var dictionaryHashFunction: JsAny?
}

/** Upstream `class DictionaryBuilder`: builds dictionary-encoded columns. */
external class DictionaryBuilder(options: DictionaryBuilderOptions) : Builder {
    /** The builder of the dictionary indices. */
    val indices: IntBuilder

    /** The builder of the dictionary values. */
    val dictionary: Builder

    /** Maps a value to its dictionary key (string or number). */
    fun valueToKey(value: JsAny?): JsAny
}
