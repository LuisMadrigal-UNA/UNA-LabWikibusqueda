package com.julio.luis.wikibusqueda.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julio.luis.wikibusqueda.data.model.WikiPage
import com.julio.luis.wikibusqueda.data.repository.WikiRepository
import com.julio.luis.wikibusqueda.util.WikiConstants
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
    private val repository = WikiRepository()
    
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
                delay(WikiConstants.DEBOUNCE_TIME)
                val response = repository.searchPages(query)
                uiState = WikiUiState.Success(response.pages)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("WikiViewModel", "Error al buscar: ${e.message}", e)
                uiState = WikiUiState.Error
            }
        }
    }
}
