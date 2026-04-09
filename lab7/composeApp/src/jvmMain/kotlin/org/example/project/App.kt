package org.example.project

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.unit.dp
import io.ktor.client.request.*
import io.ktor.client.statement.*
import kotlinx.coroutines.launch
import org.jetbrains.skia.Image as SkiaImage
import java.awt.Desktop
import java.net.URI

// Функція для відкриття браузера
fun openUrlInBrowser(url: String) {
    try {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(URI(url))
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

@Composable
fun App() {
    MaterialTheme {
        val apiClient = remember { NewsApiClient() }
        val coroutineScope = rememberCoroutineScope()

        val apiKey = "b21f0d6e12c64013810f999dc4736263"

        var articles by remember { mutableStateOf(emptyList<Article>()) }
        var selectedArticle by remember { mutableStateOf<Article?>(null) }
        var isLoading by remember { mutableStateOf(false) }
        var searchQuery by remember { mutableStateOf("Technology") }
        var language by remember { mutableStateOf("en") }

        if (selectedArticle == null) {
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Тема (напр., Apple, Space)") },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    OutlinedTextField(
                        value = language,
                        onValueChange = { language = it },
                        label = { Text("Мова (en, de, uk)") },
                        modifier = Modifier.width(120.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = {
                        coroutineScope.launch {
                            isLoading = true
                            articles = apiClient.getNews(searchQuery, language, apiKey)
                            isLoading = false
                        }
                    }) {
                        Text("Шукати")
                    }
                }

                Spacer(Modifier.height(16.dp))

                if (isLoading) {
                    CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                } else {
                    LazyColumn(Modifier.fillMaxSize()) {
                        items(articles) { article ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .clickable { selectedArticle = article },
                                elevation = 4.dp
                            ) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(article.title, style = MaterialTheme.typography.h6)
                                    Spacer(Modifier.height(4.dp))
                                    Text("Джерело: ${article.source?.name ?: "Невідомо"}", style = MaterialTheme.typography.caption)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            val article = selectedArticle!!
            var imageBitmap by remember { mutableStateOf<ImageBitmap?>(null) }

            LaunchedEffect(article.urlToImage) {
                article.urlToImage?.let { url ->
                    try {
                        val bytes = apiClient.client.get(url).readBytes()
                        imageBitmap = SkiaImage.makeFromEncoded(bytes).toComposeImageBitmap()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }

            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Button(onClick = { selectedArticle = null }) {
                    Text("← Назад")
                }
                Spacer(Modifier.height(16.dp))
                Text(article.title, style = MaterialTheme.typography.h5)
                Spacer(Modifier.height(8.dp))

                if (imageBitmap != null) {
                    Image(
                        bitmap = imageBitmap!!,
                        contentDescription = "Зображення новини",
                        modifier = Modifier.fillMaxWidth().height(250.dp)
                    )
                }

                Spacer(Modifier.height(16.dp))
                Text(article.description ?: "Опис відсутній...", style = MaterialTheme.typography.body1)
                Spacer(Modifier.height(16.dp))

                Button(onClick = { openUrlInBrowser(article.url) }) {
                    Text("Читати в оригіналі (Відкрити браузер)")
                }
            }
        }
    }
}