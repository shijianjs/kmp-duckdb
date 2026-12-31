# Apache Arrow

`ktjs-apache-arrow` 声明了 `apache-arrow@21.2.0` 的公开接口。Arrow 是 DuckDB 返回结果的数据格式，
所以读取结果的每条路径都要经过这个模块。

```mermaid
flowchart LR
    ARR["类型化数组或普通 JS 数组"] --> TFA["tableFromArrays：调用方声明列接口"]
    TFA --> TBL["Arrow Table"]
    TBL --> READ["schema.fields / getChildAt(i) / get(row)"]
    TBL --> IPC["tableToIPC(table) → 字节流或 file 容器"]
    IPC --> BACK["tableFromIPC：字节、JSON，或异步形态"]
    ENUM["Types.Int32 / TimeUnits.MILLISECOND<br/>值类型 + 常量对象，不是裸数字"] --> TBL
```

## 构造表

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

`tableFromArrays` 接收一个「列对象」；每列是 typed array 或普通 JS 数组。上游参数类型是
`Record<string, T[] | TypedArray>`，封装保留为带类型的 `JsAny` 参数加调用方声明的接口，因此列名仍会被检查。

## 读取表

```kotlin
val fields = table.schema.fields          // 名称、类型、是否可空、元数据
val column = table.getChildAt(0.0)        // Vector<JsAny>?，一列
val value = column?.get(1.0)              // 20.0
```

也可以按行读取：`table.get(0.0)` 返回 `StructRow`，字段按名字访问。

## 序列化

```kotlin
import io.github.shijianjs.ktjs.arrow.IPCTypes
import io.github.shijianjs.ktjs.arrow.tableFromIPC
import io.github.shijianjs.ktjs.arrow.tableToIPC

val bytes = tableToIPC(table)                     // 上游默认：stream 容器
val fileBytes = tableToIPC(table, IPCTypes.file, null)  // file 容器，不压缩
val restored = tableFromIPC(bytes)
```

`tableFromIPC` 有三个 Kotlin 入口：字节（`ArrowBytes`）、Arrow 的 JSON 表示（`String`），以及
`tableFromIPCAsync`（上游原名，通过 `@JsName` 保留）用于 `Response`、blob、可读流或其 Promise。

## 类型，而不是数字

Arrow 的枚举是数值型 TypeScript 枚举，封装把每个都建模为值类型加常量对象，因此要求 `Type` 的成员
拿不到任意数字：

```kotlin
Int32().typeId                   // Types.Int32，而不是 -4.0
Utf8().isUtf8                    // 与上游 isUtf8() 对应的扩展属性
Timestamp(TimeUnits.MILLISECOND) // 单位被检查，而不是传数字
```

IPC 容器（`IPCWriteType` 与 `IPCTypes.file` / `IPCTypes.stream`）、`Data` 的 buffer 槽位
（`BufferType`）同理。

## 表之外的接口

子包按上游目录镜像：

- `ktjs.arrow.builder`：全部具体 builder（`Int32Builder`、`Utf8Builder` 等），可不经 `makeBuilder` 直接写列。
- `ktjs.arrow.io`：`ByteStream`、`AsyncByteStream`、`AsyncByteQueue` 与可读/可写接口。
- `ktjs.arrow.ipc`：`RecordBatchReader` / `RecordBatchWriter`（stream、file、JSON 三套）、
  `MessageReader` / `AsyncMessageReader` / `JSONMessageReader`；`compressionRegistry` 在
  `ktjs.arrow.ipc.compression`。
- `ktjs.arrow.visitor`：`Visitor` 及全部 `visit*` 签名。

`compareSchemas`、`compareFields`、`compareTypes` 以顶层函数（以及 `arrowUtil`，即上游 `util` 命名空间）提供；
`util` 的其余成员是 Arrow 内部工具，按 `docs/development/arrow-coverage.md` 明确不纳入。
