package org.example.project

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class NewsApiClient {
    val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }

    suspend fun getNews(query: String, language: String, apiKey: String): List<Article> {
        return try {
            val url = "https://newsapi.org/v2/everything?q=$query&language=$language&apiKey=$apiKey"
            val response: NewsResponse = client.get(url).body()
            response.articles
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}