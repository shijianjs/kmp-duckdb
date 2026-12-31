# Arrow coverage

## 来源与范围

- 来源：`apache-arrow` 21.2.0（本地克隆 `S:\workspace\github\apache\arrow-js`，包的公开入口
  `index.ts` → `src/Arrow.node.ts` → `src/Arrow.ts`）。
- 核对日期：2026-11-15。
- 范围：`src/Arrow.ts` 顶层 `export` 的每一个条目（类型、值、模块级函数）。每一项记作一个清单条目；
  上游把若干同类类型写在同一条 `export` 里（如 `Int8 … Uint64`）时合并为一条，因为它们在 Kotlin 侧同一个
  文件、同一批测试覆盖。
- 不纳入统计：`lib/` 构建产物、内部 `fb/` 生成的 flatbuffer 代码（除 `MessageHeader` / `CompressionType`
  两个枚举）、`perf/`、`test/`。

## 统计

| 状态 | 数量 |
| --- | ---: |
| 总计 | 50 |
| 已完成 | 49 |
| 明确不做 | 1 |
| 待完成 | 0 |

## 明确不做

| 名称 | 排除理由 |
| --- | --- |
| `util` 命名空间里除 `compareSchemas` / `compareFields` / `compareTypes` 之外的成员（`bn`、`int`、`bit`、`math`、`buffer`、`vector`、`pretty`、`interval` 等） | 这些是 Arrow 自己用来在内部处理 BN / 位图 / 字符串格式化的辅助函数，公开导出只是为了让同包内多个模块共享；消费方既不会调用它们，也没有稳定的语义承诺。包装出来只会扩大 API 面积而不增加可用性。三个 `compare*` 辅助已通过 `arrowUtil` 与同名 Kotlin 函数提供。 |

## 本轮补齐（原待完成）

### 构造器子类（`io.github.shijianjs.ktjs.arrow.builder`）

`BoolBuilder`、`NullBuilder`、`DateBuilder` / `DateDayBuilder` / `DateMillisecondBuilder`、`DecimalBuilder`、
`DictionaryBuilder`（含 `DictionaryBuilderOptions`）、`FixedSizeBinaryBuilder`、`FloatBuilder` /
`Float16Builder` / `Float32Builder` / `Float64Builder`、`IntBuilder` 与 8 个宽度子类、`TimeBuilder` 与 4 个子类、
`TimestampBuilder` 与 4 个子类、`IntervalBuilder` 与 3 个子类、`DurationBuilder` 与 4 个子类、`Utf8Builder`、
`Utf8ViewBuilder`、`LargeUtf8Builder`、`BinaryBuilder`、`BinaryViewBuilder`、`LargeBinaryBuilder`、`ListBuilder`、
`LargeListBuilder`、`FixedSizeListBuilder`、`MapBuilder`、`StructBuilder`、`UnionBuilder` /
`SparseUnionBuilder` / `DenseUnionBuilder`（含 `UnionBuilderOptions`），以及根包的 `FixedWidthBuilder` /
`VariableWidthBuilder`。

- 构造器参数统一取 `BuilderOptions`（或各自的 `*BuilderOptions`），继承成员来自根包 `Builder`；与父类同签名但
  需要换 Kotlin 返回类型的成员（`addChild` 返回子索引）用 `@JsName("addChild")` 暴露为 `addChildIndex`。
- 测试直接构造 `Int32Builder` / `Float64Builder` / `Utf8Builder` / `BoolBuilder` 并校验向量取值。

### 流与 IPC

- `io` 子包：`Readable`、`Writable`、`ReadableWritable`、`ReadableInterop`、`ArrowJSON`、`ArrowJSONLike`、
  `ReadableDOMStreamOptions`、`IteratorResult`；`ByteStream`、`AsyncByteStream`、`AsyncByteQueue`。
- `ipc` 子包：`RecordBatchReader` 族（`RecordBatchStreamReader` / `RecordBatchFileReader` /
  `AsyncRecordBatchStreamReader` / `AsyncRecordBatchFileReader` 及 `RecordBatchReaderStatics`）、
  `RecordBatchWriter` 族（stream / file / JSON writer、`RecordBatchStreamWriterOptions`、各 writer 静态类值）、
  `MessageReader` / `AsyncMessageReader` / `JSONMessageReader`。
- `ipc.metadata` 子包：`Message`（含 `MessageStatics` 类值）、`MetadataRecordBatch`、`DictionaryBatch`、
  `BufferRegion`、`FieldNode`、`BodyCompression`。
- `ipc.compression` 子包：`Codec`、`CompressionRegistry`、`compressionRegistry`。
- `visitor` 子包：`Visitor` 及全部 `visit*` 签名。

### 类型比较

- 根包 `ArrowUtil` / `arrowUtil`（`@JsName("util")`）与 `compareSchemas` / `compareFields` / `compareTypes`。

## 已完成（要点）

枚举 10 组（`Type`、`BufferType`、`DateUnit`、`TimeUnit`、`Precision`、`UnionMode`、`IntervalUnit`、
`MetadataVersion`、`MessageHeader`、`CompressionType`，数值逐条核对）；`DataType` 与全部 41 个具体类型；
`Field` / `Schema`；`Data` / `makeData`；`Vector` / `makeVector`；`MapRow` / `StructRow`；`RecordBatch`；
`Table` / `makeTable` / `tableFromArrays`；`Builder` / `makeBuilder` / `BuilderOptions`；
`vectorFromArray` / `tableFromJSON`；7 个 `isArrow*` 类型守卫；`tableToIPC` / `tableFromIPC`（含
`tableFromIPCAsync`）；以及上面「本轮补齐」列出的构造器子类、流与 IPC、类型比较、`Visitor`。

验证：`:ktjs-apache-arrow:jsBrowserTest` 17 个用例全部通过（Chromium）。原有 10 个覆盖枚举数值、类型宽度与单位、
schema 成员、`makeData` + `Vector` 取值与切片、`tableFromArrays` 读取与 IPC 往返、类型守卫；新增 7 个覆盖直接构造
builder、`ByteStream` / `AsyncByteQueue`、`RecordBatchStreamWriter` / `RecordBatchReader` 往返、`Message` 编解码、
`compressionRegistry` 注册以及 `compare*` 三个比较函数。

## 建模备注

- `Type` 等数值枚举在 Kotlin 侧是 `sealed external interface` + `Double` 工厂 + 常量对象；`Int32()` 这类类型的
  `typeId` 是共享的 `Type.Int`（上游 `Int_` 的构造行为），宽度只在 `bitWidth` 上。这条写进了 KDoc 与测试注释，
  避免后来者以为是 wrapper 的 bug。
- 子包镜像上游目录：`builder/` 对应 `builder/`，`io/` 对应 `io/`，`ipc/` 对应 `ipc/`，`ipc/metadata/` 与
  `ipc/compression/` 各自成包，`visitor/` 对应 `visitor/`；根包仍是 `Arrow.ts` 的顶层导出（`Builder.kt` 对应
  `builder.ts`，`Factories.kt` 对应 `factories.ts`）。
- 静态成员统一放 `external interface XxxStatics`，类值用 `@JsName("Xxx") external val XxxClass` 暴露
  （Kotlin 不允许同名类与属性并存）；上游未从包根导出的内部模块（`builder/buffer.ts`、`builder/valid.ts`、
  `ipc/metadata/message.ts` 的非 `Message` 类等）不声明，避免运行时 `undefined`。
