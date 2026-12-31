package io.github.shijianjs.ktjs.duckdb.wasm

import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/** Covers the bundle-selection and platform-detection entry points in a real browser. */
class PlatformTest {
    @Test
    fun platformFeaturesReportTheBrowsersCapabilities(): JsAny =
        getPlatformFeatures().then { features ->
            assertTrue(features.bigInt64Array)
            assertTrue(features.wasmSIMD)
            assertFalse(isNode())
            Unit
        }.asJsAny()

    @Test
    fun selectBundlePicksTheEhBundleWhenExceptionsAreSupportedOrFallsBackToMvp(): JsAny =
        getPlatformFeatures().then { features ->
            val bundles = unsafeJso<DuckDBBundles> {
                mvp = unsafeJso {
                    mainModule = "mvp.wasm"
                    mainWorker = "mvp.worker.js"
                }
                eh = unsafeJso {
                    mainModule = "eh.wasm"
                    mainWorker = "eh.worker.js"
                }
            }
            selectBundle(bundles).then { bundle ->
                if (features.wasmExceptions) {
                    assertEquals("eh.wasm", bundle.mainModule)
                } else {
                    assertEquals("mvp.wasm", bundle.mainModule)
                }
                assertNotNull(bundle.mainWorker)
                Unit
            }
        }.asJsAny()

    @Test
    fun selectBundleWithoutEhFallsBackToMvp(): JsAny =
        selectBundle(
            unsafeJso<DuckDBBundles> {
                mvp = unsafeJso {
                    mainModule = "only-mvp.wasm"
                    mainWorker = "only-mvp.worker.js"
                }
            },
        ).then { bundle ->
            assertEquals("only-mvp.wasm", bundle.mainModule)
            assertEquals("only-mvp.worker.js", bundle.mainWorker)
            Unit
        }.asJsAny()
}

private fun Promise<*>.asJsAny(): JsAny = this as JsAny
