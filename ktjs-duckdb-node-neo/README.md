# ktjs-duckdb-node-neo

Kotlin/JS declarations for [`@duckdb/node-api`](https://www.npmjs.com/package/@duckdb/node-api)
2.0.0-r.1, DuckDB's native Node client. Published as
`io.github.shijianjs:ktjs-duckdb-node-neo:2.0.0-r.1-kt.1`.

[English](README.md) | [简体中文](README.zh-CN.md)

- [Documentation](https://shijianjs.github.io/kmp-duckdb/user-guide/duckdb-node)
- [API reference](https://shijianjs.github.io/kmp-duckdb/api/)

```kotlin
DuckDBNodeApi.DuckDBInstance.create(":memory:")
    .then { instance ->
        instance.connect().then { connection ->
            connection.runAndReadAll("SELECT 42 AS answer").then { reader ->
                println(reader.value(0.0, 0.0))
                reader.closeSync(); connection.closeSync(); instance.closeSync()
            }
        }
    }
```

`DuckDBNodeApi` is a plain Kotlin object in front of the module: `@duckdb/node-api` is CommonJS, so a
named ESM import fails and the wrapper imports the default export and types it instead. Callers still
write `DuckDBNodeApi.DuckDBInstance.create(…)`; the class values with statics (`DuckDBAppender`,
`DuckDBDataChunk`, the value wrappers, …) are reached the same way.

Results are native JS values (`number`, `bigint`, `string`, …), kept as `DuckDBValue`/`JsAny` because
a column's type decides which one you get; the `values` package adds typed wrappers (dates, decimals,
intervals, lists, structs, maps, …) and their factories for writing and inspecting values. There is
no Arrow dependency here.

The value converters are the only upstream surface left out; reasons are in
[`docs/development/node-api-coverage.md`](../docs/development/node-api-coverage.md).
