package ua.application.tech1.data.repository

import ua.application.tech1.BuildConfig
import ua.application.tech1.data.api.NewsApi
import ua.application.tech1.data.model.Article


class NewsRepository(
    private val api: NewsApi
) {

    suspend fun getNews(category: String): List<Article> {
        val response = api.getTopHeadlines(
            country = "us",
            category = category,
            pageSize = 20,
            apiKey = BuildConfig.NEWS_API_KEY
        )

        return response.articles
    }

    suspend fun searchNews(query: String): List<Article> {
        val response = api.searchNews(
            query = query,
            pageSize = 20,
            apiKey = BuildConfig.NEWS_API_KEY
        )

        return response.articles
    }

}