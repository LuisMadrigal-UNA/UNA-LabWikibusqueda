package com.obando.fonseca.wikibusqueda.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.obando.fonseca.wikibusqueda.data.WikiPage
import com.obando.fonseca.wikibusqueda.viewModel.WikiUiState
import com.obando.fonseca.wikibusqueda.viewModel.WikiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: WikiViewModel,
    onNavigateToArticle: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Wiki Búsqueda") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            TextField(
                value = query,
                onValueChange = {
                    query = it
                    viewModel.onSearchQueryChanged(it)
                },
                label = { Text("Buscar artículo...") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            when (val state = viewModel.uiState) {
                is WikiUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is WikiUiState.Success -> {
                    WikiList(pages = state.results, onNavigateToArticle = onNavigateToArticle)
                }
                is WikiUiState.Error -> {
                    Text("Error al cargar resultados", color = MaterialTheme.colorScheme.error)
                }
                is WikiUiState.Idle -> {
                    Text("Empieza a escribir para buscar")
                }
            }
        }
    }
}

@Composable
fun WikiList(pages: List<WikiPage>, onNavigateToArticle: (String) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(pages) { page ->
            WikiCard(page = page, onClick = { onNavigateToArticle(page.key) })
        }
    }
}

@Composable
fun WikiCard(page: WikiPage, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            page.thumbnail?.url?.let { url ->
                AsyncImage(
                    model = "https:$url",
                    contentDescription = null,
                    modifier = Modifier.size(60.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Column {
                Text(text = page.title, style = MaterialTheme.typography.titleMedium)
                page.description?.let {
                    Text(text = it, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                }
            }
        }
    }
}
