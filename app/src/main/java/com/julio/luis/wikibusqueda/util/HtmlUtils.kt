package com.julio.luis.wikibusqueda.util

import android.text.Html
import androidx.core.text.HtmlCompat

object HtmlUtils {
    fun cleanHtml(html: String?): String {
        if (html == null) return ""
        return HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY).toString()
    }
}
