package demo.page.arrow

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class ArrowTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val roundTripHeading: String,
    val roundTripHint: String,
) : Localized
