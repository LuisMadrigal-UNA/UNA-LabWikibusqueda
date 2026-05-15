package com.julio.luis.wikibusqueda.data.network

import com.julio.luis.wikibusqueda.data.model.WikiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WikiApiService {
    @GET("api.php?action=query&format=json&list=search&utf8=1&formatversion=2")
    suspend fun searchWikipedia(
        @Query("srsearch") query: String
    ): WikiResponse
}
