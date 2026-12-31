# TODO

## kmp-duckdb：Kotlin/JS wrapper + 演示页 + 文档站

为 DuckDB 与 Apache Arrow 的三个 npm 包提供 Kotlin/JS wrapper，并配上中英双语的演示页与文档站。
本阶段只做 JS 目标。

- 总计：114
- 已完成：106
- 明确不做：7
- 待完成：1

详细清单：[coverage.md](docs/development/coverage.md)
分模块清单：[arrow-coverage.md](docs/development/arrow-coverage.md)、
[duckdb-wasm-coverage.md](docs/development/duckdb-wasm-coverage.md)、
[node-api-coverage.md](docs/development/node-api-coverage.md)
技术取向：[technical-decisions.md](docs/development/technical-decisions.md)

### 当前待办

- [ ] `ktjs-duckdb-wasm` 剩余的独立运行时测试（OPFS、`copyFileTo*`）。`selectBundle` 分支与
      `getPlatformFeatures` 已由 `:ktjs-duckdb-wasm:jsBrowserTest` 覆盖。

### 已验证

- 本地：`:ktjs-apache-arrow:jsBrowserTest` 17 passed、`:ktjs-duckdb-wasm:jsBrowserTest` 3 passed、
  `:ktjs-duckdb-node-neo:jsNodeTest` 8 passed、`:demo:e2eTest` 6 passed、`:docs:docusaurusBuild`
  两个 locale 通过、`pagesSite` 通过。
- demo 换成 `ktjs-demo-kit` 外壳后重跑：`:demo:jsBrowserDistribution` 通过；浏览器实测总览 / 控制台 /
  Arrow 三页，DuckDB 真起 worker 并跑出 12 行 Arrow 结果、语言切换就地改写且结果保留、无 console 报错。
- GitHub Actions：`ci.yml` 全绿；`pages.yml` 已发布 <https://shijianjs.github.io/kmp-duckdb/>（文档在根、
  demo 在 `/demo/`、API 在 `/api/`，中文在 `/zh-Hans/`）。
- 首次发布 `release-1` 已完成：`ktjs-apache-arrow:21.2.0-kt.1`、`ktjs-duckdb-node-neo:2.0.0-r.1-kt.1`、
  `ktjs-duckdb-wasm:1.32.0-kt.1` 已登记到 `maven-central-publishing` hub（等待 hub 手动 upload）。

### 注意事项

- 三个模块的版本由「上游 npm 版本 + 每模块修订号」推导，只发布 `-kt.N`；改 `package.json` 或
  `wrapper-revisions.properties` 后必须刷新 `kotlin-js-store/package-lock.json`（官方源下跑
  `kotlinUpgradePackageLock`），否则 CI 在 `:kotlinStorePackageLock` 失败。
- 排除项都有具体理由（Arrow 的 `util` 其余辅助函数、wasm 的 `parallel`、node 的转换器与版本常量等），不要再
  把它们重新讨论成「待完成」；确实要纳入时先改清单再动手。
- demo 与文档站的所有可见文案都必须中英成对；文档站新增页面要同时在 `Config.kt` 的 `sidebars()` 里登记。
