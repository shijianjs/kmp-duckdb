---
sidebar_position: 1
title: Building from source
---

# Building from source

This page is for people changing the `kmp-duckdb` repository. If you only consume the wrappers, the
[User guide](../user-guide/getting-started.md) has everything you need.

## Requirements

- JDK 21 or newer; the Gradle wrapper is checked in (Gradle 9.4.1).
- Node/npm are downloaded by the Kotlin Gradle plugin; `kotlin.js.yarn=false` keeps npm as the package
  manager.
- Chromium is downloaded by Playwright the first time browser tests run. On a slow network, point
  `PLAYWRIGHT_DOWNLOAD_HOST` at a mirror locally; never commit that setting.

## Modules

| Module | npm package | Published |
| --- | --- | --- |
| `:ktjs-apache-arrow` | `apache-arrow` | yes |
| `:ktjs-duckdb-wasm` | `@duckdb/duckdb-wasm` | yes |
| `:ktjs-duckdb-node-neo` | `@duckdb/node-api` | yes |
| `:demo` | — | no (demo under `/demo/` on Pages) |
| `:docs` | — | no (this site) |

## Build and test

```bash
./gradlew build                              # compile, Detekt, browser tests
./gradlew :ktjs-apache-arrow:jsBrowserTest   # one module's browser tests
./gradlew :ktjs-duckdb-node-neo:jsNodeTest   # the Node client, no browser needed
./gradlew :demo:e2eTest                      # Playwright suite over the bundled demo
./gradlew :docs:docusaurusBuild              # the documentation site
./gradlew pagesSite                          # docs at the root, demo under /demo/, Dokka under /api/
```

`demo` only uses its JVM target for the e2e suite; `jvmTest` is disabled, so `build` stays
browser-free.

## Wrappers and versioning

The wrappers are hand-written against the upstream `.d.ts` files; there is no code generator script.
Each module is versioned as `{upstream npm version}-kt.{revision}`: upstream versions live in the root
`package.json`, revisions in `wrapper-revisions.properties`, and the root build script turns them into
module versions. Working trees append `-SNAPSHOT`; the release workflow passes `-Pktjs.release=true`
to drop it. A revision is bumped only for the module that changed, and only bumped modules are listed
in a release.

## Lock files

After changing a revision or an npm dependency, refresh the npm lock against the official registry:

```bash
$env:npm_config_registry = 'https://registry.npmjs.org/'
./gradlew --stop
./gradlew kotlinUpgradePackageLock --rerun-tasks
```

Commit the resulting `kotlin-js-store/package-lock.json` together with the change; CI fails on
`:kotlinStorePackageLock` if the lock is stale.

## Releasing and Pages

Releases run through `.github/workflows/release.yml`: it signs the artifacts, packages one archive
per Maven coordinate and registers them with the shared Maven Central hub
(`shijianjs/maven-central-publishing`). The Pages site is deployed separately with
`gh workflow run pages.yml`.
