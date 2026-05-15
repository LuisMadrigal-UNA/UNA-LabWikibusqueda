package com.julio.luis.wikibusqueda.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julio.luis.wikibusqueda.data.model.WikiPage
import com.julio.luis.wikibusqueda.data.repository.WikiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WikiViewModel(private val repository: WikiRepository) : ViewModel() {
    private val _searchResults = MutableStateFlow<List<WikiPage>>(emptyList())
    val searchResults: StateFlow<List<WikiPage>> = _searchResults

    fun search(query: String) {
        viewModelScope.launch {
            val response = repository.search(query)
            _searchResults.value = response.query?.search ?: emptyList()
        }
    }
}
