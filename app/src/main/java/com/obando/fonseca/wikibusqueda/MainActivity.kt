package com.obando.fonseca.wikibusqueda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.obando.fonseca.wikibusqueda.ui.screens.ArticleScreen
import com.obando.fonseca.wikibusqueda.ui.screens.SearchScreen
import com.obando.fonseca.wikibusqueda.ui.theme.WikibusquedaTheme
import com.obando.fonseca.wikibusqueda.viewModel.WikiViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WikibusquedaTheme {
                val navController = rememberNavController()
                val wikiViewModel: WikiViewModel = viewModel()

                NavHost(navController = navController, startDestination = "search") {
                    composable("search") {
                        SearchScreen(
                            viewModel = wikiViewModel,
                            onNavigateToArticle = { key ->
                                navController.navigate("article/$key")
                            }
                        )
                    }
                    composable("article/{articleKey}") { backStackEntry ->
                        val articleKey = backStackEntry.arguments?.getString("articleKey") ?: ""
                        ArticleScreen(
                            articleKey = articleKey,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
