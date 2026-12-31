# Coverage

三个 wrapper 模块的 API 覆盖、演示页与文档站的状态，以及验证结果。

## 来源与范围

- Arrow：`apache-arrow` 21.2.0，清单见 [`arrow-coverage.md`](arrow-coverage.md)（50 项）。
- DuckDB WASM：`@duckdb/duckdb-wasm` 1.32.0，清单见 [`duckdb-wasm-coverage.md`](duckdb-wasm-coverage.md)（7 项）。
- DuckDB Node：`@duckdb/node-api` 2.0.0-r.1，清单见 [`node-api-coverage.md`](node-api-coverage.md)（45 项）。
- 项目级事项（演示页、文档、CI、发布、Pages）：见本文件的「项目事项」一节（12 项）。
- 核对日期：2026-12-31。

## 统计

| 状态 | 数量 |
| --- | ---: |
| 总计 | 114 |
| 已完成 | 106 |
| 明确不做 | 7 |
| 待完成 | 1 |

分模块：

| 范围 | 总计 | 已完成 | 明确不做 | 待完成 |
| --- | ---: | ---: | ---: | ---: |
| Arrow | 50 | 49 | 1 | 0 |
| DuckDB WASM | 7 | 6 | 1 | 0 |
| DuckDB Node | 45 | 40 | 5 | 0 |
| 项目事项 | 12 | 11 | 0 | 1 |

WASM 的 7 项按「上游 `packages/duckdb-wasm/src/index.ts` 导出的子模块」计数：`bindings`、`log`、`parallel`、
`status`、`platform`、`version`、`worker`。其中 `parallel` 排除（只导出内部线程池配置常量，语义已由
`DuckDBConfig.maximumThreads` 覆盖）；其余 6 项已声明并通过 `compileKotlinJs`。

`ktjs-duckdb-wasm` 已新增 `jsBrowserTest`，在真实 Chromium 里验证 `getPlatformFeatures` 与 `selectBundle` 的
分支选择（eh / mvp）；完整的实例化、`copyFileTo*` 与 OPFS 路径仍由 demo 的 e2e 套件端到端覆盖（它真的启动
worker、加载 `duckdb-mvp.wasm`、执行 SQL 并读回 Arrow 表）。剩余缺口记在项目事项的待办里。

## 项目事项

已完成：

1. 从模板派生仓库（`settings.gradle.kts`、根 `build.gradle.kts`、`package.json`、`wrapper-revisions.properties`、
   Dependabot、Gradle wrapper）。
2. 三个 wrapper 模块的声明与 KDoc，全部通过 `compileKotlinJs`。
3. Arrow 浏览器测试（17 个用例：原有 10 个 + builder / IPC / 流 / 比较 7 个）。
4. Node 测试（8 个用例，真实 Node 运行时：原有 3 个 + Appender / DataChunk / 值包装 / PendingResult 等 5 个）。
5. WASM 浏览器测试（3 个用例：平台特性与 `selectBundle` 分支）。
6. demo 页面（中英文就地切换、DuckDB WASM 控制台、Arrow 往返）；SQL 输入框铺满控制台宽度。
7. demo e2e 套件（6 个用例，Playwright + 打包产物）。
8. 文档站（中英双语，`docusaurusBuild` 两个 locale 均通过）。
9. README（根与三个模块，各中英两份）、`AGENTS.md`、`TODO.md`、`docs/development/*`。
10. `pagesSite`：根目录文档、`/demo/`、`/api/`（Dokka 聚合）三处产物齐全，本地与 Actions 均通过。
11. 首次发布 `release-1`：`ktjs-apache-arrow:21.2.0-kt.1`、`ktjs-duckdb-node-neo:2.0.0-r.1-kt.1`、
    `ktjs-duckdb-wasm:1.32.0-kt.1` 已通过 `release.yml` 注册到 hub。

待完成：

- [ ] `ktjs-duckdb-wasm` 剩余的独立运行时测试：OPFS 与 `copyFileTo*`（`selectBundle` 已覆盖）。

## 验证记录

| 命令 | 结果 |
| --- | --- |
| `:ktjs-apache-arrow:jsBrowserTest` | 17 passed（Chromium） |
| `:ktjs-duckdb-wasm:jsBrowserTest` | 3 passed（Chromium） |
| `:ktjs-duckdb-node-neo:jsNodeTest` | 8 passed（Node） |
| `:demo:e2eTest` | 6 passed（Playwright / Chromium，打包产物） |
| `:docs:docusaurusBuild` | en + zh-Hans 均 SUCCESS |
| `pagesSite` | 本地 SUCCESS；`build/pages` 下 `index.html`、`demo/`（含 `duckdb/*.wasm`）、`api/` 齐全 |
| `ci.yml`（GitHub Actions，Ubuntu + JDK 21） | success：`build`、`pagesSite`、`:demo:e2eTest` |
| `pages.yml`（GitHub Actions） | success：已发布到 <https://shijianjs.github.io/kmp-duckdb/> |
| `compileKotlinJs`（三模块 + demo） | OK |

## 统计口径

每个清单条目只属于一个状态，`总数 = 已完成 + 明确不做 + 待完成`。上游「把一整类类型写在同一条 export 里」
时合并为一条（如 Arrow 的 `Int8 … Uint64`）；某一类里的具体子类若需要逐个建模，则在专项文档里拆成子项。
排除项必须给出具体理由，不能用「暂时不做」代替。
