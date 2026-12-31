---
sidebar_position: 1
---

# 从源码构建

本页面向修改 `kmp-duckdb` 仓库的人。只使用封装库的话，看[用户指南](../user-guide/getting-started.md)就够了。

## 环境要求

- JDK 21 或更高；Gradle wrapper 已提交（Gradle 9.4.1）。
- Node 与 npm 由 Kotlin Gradle 插件自动下载；`kotlin.js.yarn=false` 让 npm 继续作为包管理器。
- 第一次跑浏览器测试时由 Playwright 下载 Chromium。网络慢时可以在本机设置
  `PLAYWRIGHT_DOWNLOAD_HOST` 指向镜像，不要把该设置提交进仓库。

## 模块

| 模块 | npm 包 | 是否发布 |
| --- | --- | --- |
| `:ktjs-apache-arrow` | `apache-arrow` | 是 |
| `:ktjs-duckdb-wasm` | `@duckdb/duckdb-wasm` | 是 |
| `:ktjs-duckdb-node-neo` | `@duckdb/node-api` | 是 |
| `:demo` | — | 否（发布在 Pages 的 `/demo/`） |
| `:docs` | — | 否（本站） |

## 构建与测试

```bash
./gradlew build                              # 编译、Detekt、浏览器测试
./gradlew :ktjs-apache-arrow:jsBrowserTest   # 单个模块的浏览器测试
./gradlew :ktjs-duckdb-node-neo:jsNodeTest   # Node 客户端，不需要浏览器
./gradlew :demo:e2eTest                      # 针对打包后演示页的 Playwright 套件
./gradlew :docs:docusaurusBuild              # 文档站
./gradlew pagesSite                          # 文档在根、demo 在 /demo/、Dokka 在 /api/
```

`demo` 的 JVM 目标只承载 e2e 套件（`jvmTest` 已禁用），所以 `build` 不依赖浏览器。

## 封装与版本

封装按上游 `.d.ts` 手写，没有代码生成脚本。每个模块的版本是
`{上游 npm 版本}-kt.{修订号}`：上游版本在根 `package.json`，修订号在 `wrapper-revisions.properties`，
根构建脚本推导成模块版本。工作树额外带 `-SNAPSHOT`，发布工作流传 `-Pktjs.release=true` 去掉它。
只提升实际变更模块的修订号，发布命令里也只列这些模块。

## 锁文件

修改修订号或 npm 依赖后，先切回官方源再刷新 npm 锁文件：

```bash
$env:npm_config_registry = 'https://registry.npmjs.org/'
./gradlew --stop
./gradlew kotlinUpgradePackageLock --rerun-tasks
```

把更新后的 `kotlin-js-store/package-lock.json` 与改动一起提交；锁文件过期时 CI 会在
`:kotlinStorePackageLock` 失败。

## 发布与 Pages

发布走 `.github/workflows/release.yml`：签名产物、为每个 Maven 坐标打一个归档，并注册到共享的
Maven Central hub（`shijianjs/maven-central-publishing`）。Pages 站点由
`gh workflow run pages.yml` 单独部署。
