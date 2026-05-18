package com.julio.luis.wikibusqueda.util

object WikiConstants {
    const val BASE_URL = "https://es.wikipedia.org/"
    const val SEARCH_LIMIT = 10
    const val DEBOUNCE_TIME = 500L
    const val ARTICLE_API_URL = "https://es.wikipedia.org/api/rest_v1/page/mobile-html/"

    val THUMBNAIL_STEPS = listOf(20, 40, 60, 120, 250, 330, 500, 960, 1280, 1920, 3840)
}
