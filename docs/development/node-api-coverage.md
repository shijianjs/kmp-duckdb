# DuckDB Node API coverage

## 来源与范围

- 来源：`@duckdb/node-api` 2.0.0-r.1（本地克隆 `S:\workspace\github\duckdb\duckdb-node-neo`，
  包的公开入口 `api/src/index.ts` → `api/src/duckdb.ts`）。
- 核对日期：2026-11-15。
- 范围：`api/src/duckdb.ts` 里 `export * from './…'` 的每一个模块，共 45 项。
- 不纳入统计：`bindings/`（C 层绑定）、`tools/`、构建配置。

## 统计

| 状态 | 数量 |
| --- | ---: |
| 总计 | 45 |
| 已完成 | 40 |
| 明确不做 | 5 |
| 待完成 | 0 |

## 已完成

基础部分：`DuckDBInstance`、`DuckDBConnection`、`DuckDBResult`、`DuckDBMaterializedResult`、
`DuckDBResultReader`、`DuckDBPreparedStatement`、`DuckDBType`、`DuckDBTypeId`、`DuckDBLogicalType`、
`values`（值类型别名）、`sql`（SQL 语句类型别名）、`enums`（读取与语句用的枚举字面量）。

本轮补齐：

- `DuckDBAppender`（全部 `append*` 与 `endRow` / `flushSync` / `clear` / `closeSync`）。
- `DuckDBDataChunk` / `DuckDBDataChunkWriter`（按列、按行、按对象读写；`create` / `forAppender` 静态类值）；
  带 `DuckDBValueConverter` / `ToDuckDBValueConverter` 参数的 `convert*` 方法接受裸 `JsAny` 转换器对象
  （转换器接口本身按「明确不做」没有包装）。
- `DuckDBVector` 与 `lib/vectors/` 下全部具体向量接口、`DuckDBValidity`（统一在 `vectors` 子包）。
- `DuckDBPendingResult` 与 `DuckDBPendingResultState` 常量对象、`DuckDBExtractedStatements`、
  `DuckDBPreparedStatementCollection`、`DuckDBInstanceCache`、`DuckDBClientContext`。
- `DuckDBScalarFunction` 及 Bind / Init / Info，`DuckDBTableFunction` 及 Bind / Init / Info（含 options 接口与
  回调类型别名）。
- `values` 子包的 23 个值包装接口（日期时间、时间戳、`Interval`、`Blob`、`Bit`、`Geometry`、`Decimal`、`UUID`、
  `List` / `Array` / `Struct` / `Map` / `Tuple` / `Union` / `Variant`）与上游同名工厂（`dateValue`、
  `listValue`、`decimalValue`、`jsBigInt` 等）；静态成员通过 `DuckDBNodeApi` 上的对应类值访问。
- `DuckDBConnection` 补上 `stream*` / `start*` / `extractStatements` / `createAppender` /
  `registerTableFunction` / `registerScalarFunction` 与 `clientContext` 访问。

验证：`:ktjs-duckdb-node-neo:jsNodeTest` 8 个用例在真实 Node 上通过。原有 3 个覆盖内存库读取、绑定参数与预处理
语句重复绑定；新增 5 个覆盖 Appender 写入、DataChunk 列/行/向量读写、DataChunkWriter 缓冲写入、值包装类与
工厂（Date/Decimal/List/Blob/UUID/Interval/Bit 等）、PendingResult / ExtractedStatements / InstanceCache。

已知限制：`DuckDBType` 上游还会把 `lib/types/` 的各个具体类型子类（`DuckDBIntegerType` 等）一并导出，本封装
仍以统一的 `DuckDBType` 接口表达列类型（`typeId` + `toString`），没有逐个建模这些子类及其静态常量函数。

## 明确不做

| 名称 | 排除理由 |
| --- | --- |
| `configurationOptionDescriptions` | 上游导出的是「配置项名称 → 说明文字」的静态字典，给 CLI 打帮助信息用；Kotlin 使用方要写配置项时直接写字符串常量即可，包一层不增加类型安全。 |
| `DuckDBValueConverter` / `DuckDBValueConverters` / `JSDuckDBValueConverter` / `JsonDuckDBValueConverter` / `ToDuckDBValueConverter(s)` / `JSToDuckDBValueConverter` | 这些是自定义类型转换器的注册机制，用于把自定义 JS 类映射成 DuckDB 值。本阶段的值取舍是「原生 JS 值 + `JsAny`」，引入转换器需要同时建模它的泛型映射表（`JSTypeForTypeId` 一族），成本远高于收益。需要传转换器的 `DataChunk` / `DataChunkWriter` 方法直接接受 `JsAny`。 |
| `JSInputTypeForTypeId` / `JSTypeForTypeId` / `JsonTypeForTypeId` | 上游用它们做编译期类型映射（「某 TypeId 对应哪种 JS 输入类型」）。Kotlin 侧无法表达按类型 id 的条件类型，`JsAny` + KDoc 说明才是诚实的表达；单独包装这些别名没有调用点。 |
| `readValue` | 单值读取辅助，已被 `DuckDBResultReader.value` 覆盖。 |
| `version` | 上游导出的是版本字符串常量，Kotlin 侧一行 `const val` 就够；等到有人真的需要按版本分支时再补。 |

## 待完成

无。

## 建模备注

- `@duckdb/node-api` 是 CommonJS 包，上游导出对象在运行时组装，Node 的 ESM 静态分析看不到具名导出。
  封装导入 default 导出（`@JsName("default") external val duckdbModule`）并声明其形状，再用
  `object DuckDBNodeApi` 转发；类值放 `external interface`（Kotlin 的 `external class` 不能带 companion）。
- 值包装类不在模块顶层具名导入，而是通过 `duckdbModule` 上的类值用 `constructN` 辅助函数 `new` 出来；
  这样既避开 CommonJS 具名导出的问题，又保留了 `DuckDBDateValue.Epoch` 这类静态成员的访问。
- 按上游 `lib/` 目录拆分子包：`values`（`lib/values/`，值包装接口与工厂）、`vectors`（`lib/vectors/`，向量接口）；
  其余类按上游文件一一对应到根包（`Appender.kt`、`DataChunk.kt`、`PendingResult.kt` 等）。
- `DuckDBInstance.create(null)` 在上游会因参数校验抛 `TypeError: A string was expected`；内存库要写
  `":memory:"`。这条写进了 KDoc 与测试。
