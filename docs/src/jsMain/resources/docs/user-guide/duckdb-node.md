---
id: duckdb-node
title: DuckDB Node client
sidebar_position: 5
---

`ktjs-duckdb-node-neo` declares `@duckdb/node-api@2.0.0-r.1`, DuckDB's native client for Node: no
wasm, no worker, real threads and real files.

## One thing to know first

`@duckdb/node-api` is a CommonJS package whose exports are built at runtime, so an ESM
`import { DuckDBInstance }` fails with a `Named export not found` error. The wrapper therefore
imports the module's default export and types it, and re-exposes the classes through
`DuckDBNodeApi`:

```kotlin
import io.github.shijianjs.ktjs.duckdb.node.DuckDBNodeApi

DuckDBNodeApi.DuckDBInstance.create(":memory:")
```

`create` takes a file path — `":memory:"` for an in-memory database. (Passing a Kotlin `null` for
"no path" is not the same thing: upstream validates the argument as a string.)

```mermaid
flowchart LR
    CJS["@duckdb/node-api: CommonJS, exports built at runtime"] --> DEF["import the default export and type it"]
    DEF --> API["DuckDBNodeApi.DuckDBInstance.create(path)"]
    API --> CONN["instance.connect()"]
    CONN --> RUN["run / runAndRead / runAndReadAll / runAndReadUntil"]
    RUN --> ROWS["getRows / getRowObjects / getRowsJson<br/>native JS values, BIGINT comes back as bigint"]
    CONN --> PREP["prepare → bind(positional or named) → run"]
```

## Connect and run

```kotlin
DuckDBNodeApi.DuckDBInstance.create(":memory:")
    .then { instance ->
        instance.connect().then { connection ->
            connection.runAndReadAll("SELECT 42 AS answer").then { reader ->
                val answer = reader.value(0.0, 0.0)
                println(answer)
                reader.closeSync()
                connection.closeSync()
                instance.closeSync()
            }
        }
    }
```

`run` executes without reading, `runAndRead` returns a `DuckDBResult`, `runAndReadAll` returns a
`DuckDBMaterializedResult` (rows in chunks), and `runAndReadUntil` stops at a row limit.

## Values

The reader gives back native JS values, which the wrapper keeps as `DuckDBValue` (`JsAny`) because a
single result column can hold `number`, `bigint`, `string`, `boolean`, `null`, list or object
depending on its type:

```kotlin
val rows = reader.getRows()       // Array<Array<DuckDBValue>>
val objects = reader.getRowObjects()  // one object per row, keyed by column name
val json = reader.getRowsJson()   // the JSON representation
```

`range()` columns are `BIGINT`, i.e. JS `bigint`; compare them as text or cast deliberately rather
than assuming `number`. `columnTypesJson()` / `columnType(i)` describe what each column holds, and
`DuckDBTypeId` names the ids.

The `ktjs.duckdb.node.values` package adds typed wrappers and upstream's factories for values that
need more than a primitive: `dateValue`, `timeValue`, `timestampValue`, `intervalValue`,
`decimalValue`, `blobValue`, `uuidValue`, `listValue`, `structValue`, `mapValue`, …. Their statics
(`DuckDBDateValue.Epoch`, `DuckDBBitValue.fromString`, …) are reached through
`DuckDBNodeApi.DuckDBDateValue` and friends.

## Bulk writes and chunks

```kotlin
val appender = connection.createAppender("t")
appender.appendInteger(1.0)
appender.appendVarchar("a")
appender.endRow()
appender.flushSync()
appender.closeSync()
```

For chunk-level access, `DuckDBNodeApi.DuckDBDataChunk.create(types, rowCount)` builds a
`DuckDBDataChunk` whose columns are read/written with `getColumnValues` / `setColumnValues` or whose
vectors are reached with `getColumnVector`; `DuckDBNodeApi.DuckDBDataChunkWriter.forAppender` buffers
plain rows into chunks for an appender.

## Prepared statements

```kotlin
val prepared = connection.prepare("SELECT ?::INTEGER + 1 AS answer")
prepared.bind(arrayOf(1.0), null)  // positional, by index
prepared.bind(arrayOf("x"), null)  // positional value; named bindings use a JS object
```

`bind` accepts `Array<DuckDBValue?>` for the same reason `getRows` returns values: the parameter value
is typed by the statement. `run`, `runAndRead` and `runAndReadAll` execute it, `clearBindings`
resets it, and `destroySync` frees it.

## Advanced entry points

`connection.start(sql)` / `connection.startStream(sql)` return a `DuckDBPendingResult` whose tasks you
drive with `runTask` / `runAllTasks`; `connection.extractStatements(sql)` prepares each statement in a
SQL string; `DuckDBNodeApi.DuckDBInstanceCache.singleton` is the process-wide instance cache.
`DuckDBScalarFunction` and `DuckDBTableFunction` (with their Bind/Init/Info types) declare the
user-defined function API and are registered with `registerScalarFunction` / `registerTableFunction`.

The value converter interfaces are the only upstream surface left out (the `convert*` methods on data
chunks accept the raw converter object); details are in `docs/development/node-api-coverage.md`.
