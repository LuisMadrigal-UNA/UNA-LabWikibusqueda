package com.julio.luis.wikibusqueda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julio.luis.wikibusqueda.ui.screens.ArticleScreen
import com.julio.luis.wikibusqueda.ui.screens.SearchScreen
import com.julio.luis.wikibusqueda.ui.theme.WikibusquedaTheme
import com.julio.luis.wikibusqueda.viewmodel.WikiViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WikibusquedaTheme {
                var currentArticleKey by remember { mutableStateOf<String?>(null) }
                val viewModel: WikiViewModel = viewModel()

                if (currentArticleKey == null) {
                    SearchScreen(
                        viewModel = viewModel,
                        onNavigateToArticle = { key ->
                            currentArticleKey = key
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    BackHandler {
                        currentArticleKey = null
                    }
                    ArticleScreen(
                        articleKey = currentArticleKey!!,
                        onBack = { currentArticleKey = null }
                    )
                }
            }
        }
    }
}
