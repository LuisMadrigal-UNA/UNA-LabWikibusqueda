package com.julio.luis.wikibusqueda.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.julio.luis.wikibusqueda.data.repository.WikiRepository

class WikiViewModelFactory(private val repository: WikiRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WikiViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WikiViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
