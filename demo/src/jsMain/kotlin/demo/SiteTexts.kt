package demo

import io.github.shijianjs.ktjs.demo.i18n.SiteTexts as Copy
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations

/**
 * Every string the layout and the navigation show, one copy per language.
 *
 * One object per language, declared once in [translations]; group and route ids come from [SiteMenu],
 * so a menu label and a heading cannot drift apart.
 */
internal object SiteTexts {

    private val englishSite: Copy = Copy(
        i18nLang = Langs.EN,
        siteTitle = "kmp-duckdb",
        langLabel = "English",
        languageLabel = "Language",
        themeLabel = "Theme",
        docsLabel = "Docs",
        siteDocsLabel = "Documentation",
        apiLabel = "API reference",
        sourceLabel = "GitHub",
        lightLabel = "Light",
        darkLabel = "Dark",
        systemLabel = "Follow browser",
        groupTitles = mapOf(
            SiteMenu.Groups.START.id to "Getting started",
            SiteMenu.Groups.WASM.id to "Running in the browser",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "Overview",
            SiteMenu.Pages.CONSOLE to "SQL console",
            SiteMenu.Pages.ARROW to "Arrow round trip",
        ),
    )

    private val chineseSite: Copy = Copy(
        i18nLang = Langs.ZH_HANS,
        siteTitle = "kmp-duckdb",
        langLabel = "中文",
        languageLabel = "语言",
        themeLabel = "外观",
        docsLabel = "文档",
        siteDocsLabel = "使用文档",
        apiLabel = "API 文档",
        sourceLabel = "GitHub 仓库",
        lightLabel = "亮色",
        darkLabel = "暗色",
        systemLabel = "跟随浏览器",
        groupTitles = mapOf(
            SiteMenu.Groups.START.id to "开始",
            SiteMenu.Groups.WASM.id to "在浏览器里运行",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "概览",
            SiteMenu.Pages.CONSOLE to "SQL 控制台",
            SiteMenu.Pages.ARROW to "Arrow 表往返",
        ),
    )

    /** The layout's strings, one entry per registered language. */
    val translations: Translations<Copy> = Translations(englishSite, chineseSite)
}
