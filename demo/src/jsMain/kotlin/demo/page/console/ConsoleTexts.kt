package demo.page.console

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class ConsoleTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val consoleHeading: String,
    val consoleHint: String,
    val sqlLabel: String,
    val runLabel: String,
    val loading: String,
    val ready: String,
    val failed: String,
) : Localized
