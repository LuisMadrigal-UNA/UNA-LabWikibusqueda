package com.julio.luis.wikibusqueda.data.network

import com.julio.luis.wikibusqueda.data.model.WikiSearchResponse
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface WikiApiService {
    @GET("w/rest.php/v1/search/page")
    suspend fun searchPages(
        @Query("q") query: String,
        @Query("limit") limit: Int = 10
    ): WikiSearchResponse
}

object WikiApi {
    private const val BASE_URL = "https://es.wikipedia.org/"

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("User-Agent", "WikiBusquedaApp/1.0 (contacto: julio.luis@example.com)")
                .build()
            chain.proceed(request)
        }
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()

    val retrofitService: WikiApiService by lazy {
        retrofit.create(WikiApiService::class.java)
    }
}
