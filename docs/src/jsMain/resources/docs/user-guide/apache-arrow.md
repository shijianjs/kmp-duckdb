---
id: apache-arrow
title: Apache Arrow
sidebar_position: 3
---

`ktjs-apache-arrow` declares the public surface of `apache-arrow@21.2.0`. Arrow is the data format
DuckDB hands its results back in, so this is the module every result-reading path goes through.

```mermaid
flowchart LR
    ARR["typed arrays or plain JS arrays"] --> TFA["tableFromArrays: an interface the caller declares"]
    TFA --> TBL["Arrow Table"]
    TBL --> READ["schema.fields / getChildAt(i) / get(row)"]
    TBL --> IPC["tableToIPC(table) → bytes or a file container"]
    IPC --> BACK["tableFromIPC: bytes, JSON or the async form"]
    ENUM["Types.Int32 / TimeUnits.MILLISECOND<br/>value types plus a constants object, never a bare number"] --> TBL
```

## Building a table

```kotlin
import io.github.shijianjs.ktjs.arrow.tableFromArrays
import js.buffer.ArrayBufferLike
import js.objects.unsafeJso
import js.typedarrays.Int32Array

external interface IdColumn {
    var id: Int32Array<ArrayBufferLike>
}

val ids = Int32Array<ArrayBufferLike>(3)
ids[0] = 10
ids[1] = 20
ids[2] = 30

val table = tableFromArrays(unsafeJso<IdColumn> { id = ids })
```

`tableFromArrays` takes a JS object of columns; each column is a typed array or a plain JS array.
Upstream's parameter type is `Record<string, T[] | TypedArray>`, and the wrapper keeps it as a typed
`JsAny` argument plus a caller-declared interface, so the column names are checked.

## Reading a table

```kotlin
val fields = table.schema.fields          // name, type, nullable, metadata
val column = table.getChildAt(0.0)        // Vector<JsAny>?, one typed column
val value = column?.get(1.0)              // 20.0
```

Rows can also be read as structs: `table.get(0.0)` gives a `StructRow`, whose fields are accessed by
name.

## Serializing

```kotlin
import io.github.shijianjs.ktjs.arrow.IPCTypes
import io.github.shijianjs.ktjs.arrow.tableFromIPC
import io.github.shijianjs.ktjs.arrow.tableToIPC

val bytes = tableToIPC(table)                     // upstream's default: a stream container
val fileBytes = tableToIPC(table, IPCTypes.file, null)  // a file container, no compression
val restored = tableFromIPC(bytes)
```

`tableFromIPC` has three Kotlin entry points: bytes (`ArrowBytes`), Arrow's JSON representation
(`String`), and `tableFromIPCAsync` (upstream's own name, via `@JsName`) for a `Response`, a blob, a
readable stream or a promise of any of those.

## Types, not numbers

The Arrow enums are numeric TypeScript enums, and the wrapper models each as a value type plus a
constants object, so a member that expects a `Type` cannot be handed an arbitrary number:

```kotlin
Int32().typeId                   // Types.Int32, not -4.0
Utf8().isUtf8                    // extension property mirroring upstream's isUtf8()
Timestamp(TimeUnits.MILLISECOND) // the unit is checked, not passed as a number
```

The same holds for the IPC container (`IPCWriteType` with `IPCTypes.file` / `IPCTypes.stream`) and for
the buffer slots of `Data` (`BufferType`).

## Beyond tables

The subpackages mirror upstream's directories:

- `ktjs.arrow.builder` — every concrete builder (`Int32Builder`, `Utf8Builder`, …), for writing
  columns by hand instead of through `makeBuilder`.
- `ktjs.arrow.io` — `ByteStream`, `AsyncByteStream`, `AsyncByteQueue` and the readable/writable
  interfaces.
- `ktjs.arrow.ipc` — `RecordBatchReader` / `RecordBatchWriter` (stream, file and JSON variants),
  `MessageReader` / `AsyncMessageReader` / `JSONMessageReader`, plus `compressionRegistry` in
  `ktjs.arrow.ipc.compression`.
- `ktjs.arrow.visitor` — `Visitor` with every `visit*` signature.

`compareSchemas`, `compareFields` and `compareTypes` are exposed as top-level functions (and through
`arrowUtil`, upstream's `util` namespace). The rest of `util` is internal Arrow machinery and is
documented as out of scope in `docs/development/arrow-coverage.md`.
