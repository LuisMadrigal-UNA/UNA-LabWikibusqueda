package com.julio.luis.wikibusqueda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julio.luis.wikibusqueda.data.network.WikiApiService
import com.julio.luis.wikibusqueda.data.repository.WikiRepository
import com.julio.luis.wikibusqueda.ui.screens.SearchScreen
import com.julio.luis.wikibusqueda.ui.theme.WikibusquedaTheme
import com.julio.luis.wikibusqueda.util.Constants
import com.julio.luis.wikibusqueda.viewmodel.WikiViewModel
import com.julio.luis.wikibusqueda.viewmodel.WikiViewModelFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Configuración manual de dependencias
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        val apiService = retrofit.create(WikiApiService::class.java)
        val repository = WikiRepository(apiService)
        val viewModelFactory = WikiViewModelFactory(repository)

        enableEdgeToEdge()
        setContent {
            WikibusquedaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: WikiViewModel = viewModel(factory = viewModelFactory)
                    SearchScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
