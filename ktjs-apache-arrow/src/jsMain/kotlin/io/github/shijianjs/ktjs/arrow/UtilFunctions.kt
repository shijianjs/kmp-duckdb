package io.github.shijianjs.ktjs.arrow

/*
 * Kotlin-facing shorthands for upstream's `util.compare*` helpers. They live outside the `@JsModule`
 * file because that annotation only allows external declarations in the same file.
 */

/** Upstream's `util.compareSchemas(schema, other)`: whether two schemas are equal. */
fun compareSchemas(schema: Schema, other: Schema?): Boolean = arrowUtil.compareSchemas(schema, other)

/** Upstream's `util.compareFields(field, other)`: whether two fields are equal. */
fun compareFields(field: Field, other: Field?): Boolean = arrowUtil.compareFields(field, other)

/** Upstream's `util.compareTypes(type, other)`: whether two data types are equal. */
fun compareTypes(type: DataType, other: DataType?): Boolean = arrowUtil.compareTypes(type, other)
