package com.julio.luis.wikibusqueda.data.model

data class WikiPage(
    val pageid: Int,
    val title: String,
    val snippet: String? = null,
    val fullurl: String? = null
)
