package com.julio.luis.wikibusqueda.data.model

data class WikiResponse(
    val query: WikiQuery? = null
)

data class WikiQuery(
    val search: List<WikiPage>? = null
)
