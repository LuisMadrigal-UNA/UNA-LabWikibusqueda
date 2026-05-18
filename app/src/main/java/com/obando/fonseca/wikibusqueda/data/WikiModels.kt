package com.obando.fonseca.wikibusqueda.data

import com.google.gson.annotations.SerializedName

data class WikiSearchResponse(
    @SerializedName("pages") val pages: List<WikiPage> = emptyList()
)

data class WikiPage(
    @SerializedName("id") val id: Int,
    @SerializedName("key") val key: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("thumbnail") val thumbnail: WikiThumbnail?
)

data class WikiThumbnail(
    @SerializedName("url") val url: String?
)
