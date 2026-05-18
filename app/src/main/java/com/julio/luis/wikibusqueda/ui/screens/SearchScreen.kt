package com.julio.luis.wikibusqueda.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.julio.luis.wikibusqueda.data.model.WikiPage
import com.julio.luis.wikibusqueda.util.HtmlUtils
import com.julio.luis.wikibusqueda.viewmodel.WikiUiState
import com.julio.luis.wikibusqueda.viewmodel.WikiViewModel

@Composable
fun SearchScreen(
    viewModel: WikiViewModel,
    onNavigateToArticle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier,
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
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
            WikiCardRow(page = page, onClick = { onNavigateToArticle(page.key) })
        }
    }
}

@Composable
fun WikiCardRow(page: WikiPage, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            WikiAdaptiveIcon(page = page)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = page.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                page.description?.let {
                    Text(
                        text = HtmlUtils.cleanHtml(it),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun WikiAdaptiveIcon(page: WikiPage) {
    val iconColor = remember(page.id) {
        val colors = listOf(
            Color(0xFFEF5350), Color(0xFF42A5F5), Color(0xFF66BB6A),
            Color(0xFFFFCA28), Color(0xFFAB47BC), Color(0xFF26C6DA),
            Color(0xFFFFA726), Color(0xFFEC407A), Color(0xFF78909C)
        )
        colors[Math.abs(page.id) % colors.size]
    }

    val imageUrl = page.thumbnail?.url?.let {
        if (it.startsWith("//")) "https:$it" else it
    } ?: ""

    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = com.julio.luis.wikibusqueda.R.drawable.ic_launcher_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            colorFilter = ColorFilter.tint(iconColor)
        )

        SobrescribirForeground(imageUrl = imageUrl, title = page.title)
    }
}

@Composable
fun SobrescribirForeground(imageUrl: String, title: String) {
    Image(
        painter = if (imageUrl.isNotEmpty()) {
            rememberAsyncImagePainter(
                model = imageUrl,
                error = painterResource(id = com.julio.luis.wikibusqueda.R.drawable.ic_generic_card_search),
                placeholder = painterResource(id = com.julio.luis.wikibusqueda.R.drawable.ic_generic_card_search)
            )
        } else {
            painterResource(id = com.julio.luis.wikibusqueda.R.drawable.ic_generic_card_search)
        },
        contentDescription = title,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}
