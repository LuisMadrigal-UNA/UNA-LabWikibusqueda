package com.obando.fonseca.wikibusqueda.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.obando.fonseca.wikibusqueda.data.WikiApi
import com.obando.fonseca.wikibusqueda.data.WikiPage
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

sealed interface WikiUiState {
    data class Success(val results: List<WikiPage>) : WikiUiState
    object Error : WikiUiState
    object Loading : WikiUiState
    object Idle : WikiUiState
}

class WikiViewModel : ViewModel() {
    var uiState: WikiUiState by mutableStateOf(WikiUiState.Idle)
        private set

    private var searchJob: Job? = null

    fun onSearchQueryChanged(query: String) {
        searchJob?.cancel()
        if (query.isBlank()) {
            uiState = WikiUiState.Idle
            return
        }

        searchJob = viewModelScope.launch {
            uiState = WikiUiState.Loading
            try {
                delay(500) // Debounce para no saturar la API
                val response = WikiApi.retrofitService.searchPages(query)
                uiState = WikiUiState.Success(response.pages)
            } catch (e: CancellationException) {
                // No hacer nada, es una cancelación normal por escribir rápido
                throw e
            } catch (e: Exception) {
                Log.e("WikiViewModel", "Error al buscar: ${e.message}", e)
                uiState = WikiUiState.Error
            }
        }
    }
}
