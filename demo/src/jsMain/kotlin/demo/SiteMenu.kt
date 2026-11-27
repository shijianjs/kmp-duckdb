package demo

import demo.page.arrow.ArrowPage
import demo.page.console.ConsolePage
import demo.page.overview.OverviewPage
import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.dom.element.invoke

/**
 * The site: an overview, the live console and the Arrow round trip.
 *
 * Adding a page means adding one entry here and its titles in [SiteTexts]. Group ids and route ids
 * are declared once here, and [SiteTexts] keys its titles by them, so a menu label and a page heading
 * cannot drift apart.
 */
internal object SiteMenu {

    /** The upstream packages this demo runs against; the navbar shows it under the site name. */
    const val VERSION: String = "duckdb-wasm 1.x + arrow 21"

    /** The documentation site. */
    const val DOCS_URL: String = "https://shijianjs.github.io/kmp-duckdb/"

    /** Dokka reference assembled by `pagesSite` next to the demo. */
    const val API_URL: String = "https://shijianjs.github.io/kmp-duckdb/api/"

    /** Source repository, linked from the navbar's link menu. */
    const val SOURCE_URL: String = "https://github.com/shijianjs/kmp-duckdb"

    /** The groups the pages are filed under. */
    object Groups {

        val START: Group = Group("start", "lucide:sparkles")

        val WASM: Group = Group("wasm", "lucide:database")
    }

    /** The route id of every page, which is also the key its titles are filed under. */
    object Pages {

        const val OVERVIEW: String = "overview"

        const val CONSOLE: String = "console"

        const val ARROW: String = "arrow"
    }

    val menu: DemoMenu = DemoMenu(
        listOf(
            Entry(Pages.OVERVIEW, Groups.START) { OverviewPage.NAME() },
            Entry(Pages.CONSOLE, Groups.WASM) { ConsolePage.NAME() },
            Entry(Pages.ARROW, Groups.WASM) { ArrowPage.NAME() },
        ),
    )
}
