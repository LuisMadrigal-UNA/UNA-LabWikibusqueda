package com.julio.luis.wikibusqueda.data.repository

import com.julio.luis.wikibusqueda.data.model.WikiSearchResponse
import com.julio.luis.wikibusqueda.data.network.WikiApi
import com.julio.luis.wikibusqueda.util.WikiConstants

class WikiRepository {
    suspend fun searchPages(query: String): WikiSearchResponse {
        return WikiApi.retrofitService.searchPages(
            query = query,
            limit = WikiConstants.SEARCH_LIMIT
        )
    }
}
