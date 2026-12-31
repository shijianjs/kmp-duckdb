# DuckDB Node 客户端

`ktjs-duckdb-node-neo` 声明 `@duckdb/node-api@2.0.0-r.1`，即 DuckDB 面向 Node 的原生客户端：不用 wasm、
不用 worker，有真正的线程与文件。

## 先要知道一件事

`@duckdb/node-api` 是 CommonJS 包，导出对象在运行时组装，所以在 ESM 里写
`import { DuckDBInstance }` 会报 `Named export not found`。封装因此导入模块的 default 导出并为其声明类型，
再通过 `DuckDBNodeApi` 重新暴露这些类：

```kotlin
import io.github.shijianjs.ktjs.duckdb.node.DuckDBNodeApi

DuckDBNodeApi.DuckDBInstance.create(":memory:")
```

`create` 接收文件路径——内存数据库写 `":memory:"`。（用 Kotlin 的 `null` 表示「不要路径」在这里不等价：
上游会把该参数当作字符串校验。）

```mermaid
flowchart LR
    CJS["@duckdb/node-api：CommonJS，导出在运行时才生成"] --> DEF["只取 default export 再类型化"]
    DEF --> API["DuckDBNodeApi.DuckDBInstance.create(path)"]
    API --> CONN["instance.connect()"]
    CONN --> RUN["run / runAndRead / runAndReadAll / runAndReadUntil"]
    RUN --> ROWS["getRows / getRowObjects / getRowsJson<br/>原生 JS 值，BIGINT 回来是 bigint"]
    CONN --> PREP["prepare → bind（按位置或按名字）→ run"]
```

## 连接与执行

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

`run` 只执行不读取，`runAndRead` 返回 `DuckDBResult`，`runAndReadAll` 返回 `DuckDBMaterializedResult`
（按 chunk 组织行），`runAndReadUntil` 在行数上限处停止。

## 值

reader 返回原生 JS 值；封装保留为 `DuckDBValue`（`JsAny`），因为同一列按类型可能是 `number`、`bigint`、
`string`、`boolean`、`null`、列表或对象：

```kotlin
val rows = reader.getRows()       // Array<Array<DuckDBValue>>
val objects = reader.getRowObjects()  // 每行一个对象，键为列名
val json = reader.getRowsJson()   // JSON 表示
```

`range()` 的列是 `BIGINT`，也就是 JS `bigint`；按文本比较或显式转换，不要假定是 `number`。
`columnTypesJson()` / `columnType(i)` 描述每列装什么，`DuckDBTypeId` 给出 id 名称。

`ktjs.duckdb.node.values` 子包为需要原生值以外的情形提供了有类型的包装与上游同名工厂：`dateValue`、
`timeValue`、`timestampValue`、`intervalValue`、`decimalValue`、`blobValue`、`uuidValue`、`listValue`、
`structValue`、`mapValue` 等；静态成员（`DuckDBDateValue.Epoch`、`DuckDBBitValue.fromString` 等）通过
`DuckDBNodeApi.DuckDBDateValue` 这类类值访问。

## 批量写入与 chunk

```kotlin
val appender = connection.createAppender("t")
appender.appendInteger(1.0)
appender.appendVarchar("a")
appender.endRow()
appender.flushSync()
appender.closeSync()
```

chunk 级访问用 `DuckDBNodeApi.DuckDBDataChunk.create(types, rowCount)` 创建 `DuckDBDataChunk`，按列用
`getColumnValues` / `setColumnValues` 读写或通过 `getColumnVector` 拿向量；
`DuckDBNodeApi.DuckDBDataChunkWriter.forAppender` 把普通行缓冲成 chunk 交给 appender。

## 预处理语句

```kotlin
val prepared = connection.prepare("SELECT ?::INTEGER + 1 AS answer")
prepared.bind(arrayOf(1.0), null)  // 位置参数，按索引
prepared.bind(arrayOf("x"), null)  // 位置值；命名参数用 JS 对象
```

`bind` 接收 `Array<DuckDBValue?>`，原因与 `getRows` 相同：参数值由语句本身决定类型。`run`、`runAndRead`、
`runAndReadAll` 执行它，`clearBindings` 复位，`destroySync` 释放。

## 进阶入口

`connection.start(sql)` / `connection.startStream(sql)` 返回 `DuckDBPendingResult`，用 `runTask` /
`runAllTasks` 推进任务；`connection.extractStatements(sql)` 逐个预处理 SQL 字符串里的语句；
`DuckDBNodeApi.DuckDBInstanceCache.singleton` 是进程级实例缓存。`DuckDBScalarFunction` 与
`DuckDBTableFunction`（含 Bind/Init/Info 类型）声明自定义函数 API，通过 `registerScalarFunction` /
`registerTableFunction` 注册。

唯一未纳入的上游接口是值转换器接口（DataChunk 的 `convert*` 方法直接接收裸转换器对象）；细节见
`docs/development/node-api-coverage.md`。
