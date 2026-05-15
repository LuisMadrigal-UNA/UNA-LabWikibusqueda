package com.julio.luis.wikibusqueda.data.repository

import com.julio.luis.wikibusqueda.data.model.WikiResponse
import com.julio.luis.wikibusqueda.data.network.WikiApiService

class WikiRepository(private val apiService: WikiApiService) {
    suspend fun search(query: String): WikiResponse {
        return apiService.searchWikipedia(query)
    }
}
