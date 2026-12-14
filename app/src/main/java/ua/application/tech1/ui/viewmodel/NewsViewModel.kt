package ua.application.tech1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import ua.application.tech1.data.model.Article
import ua.application.tech1.data.repository.NewsRepository
import ua.application.tech1.data.api.RetrofitClient

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val error: String? = null
)

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository(
        RetrofitClient.newsApi
    )

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState = _uiState.asStateFlow()

    private val _selectedCategory = MutableStateFlow("general")
    val selectedCategory = _selectedCategory.asStateFlow()

    init {
        loadNews()
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
        loadNews()
    }

    fun loadNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState(isLoading = true)

            try {
                val articles = repository.getNews(
                    category = _selectedCategory.value
                )

                _uiState.value = NewsUiState(
                    articles = articles
                )
            } catch (e: Exception) {
                _uiState.value = NewsUiState(
                    error = e.message ?: "Неизвестная ошибка"
                )
            }
        }
    }

    fun searchNews(query: String) {
        if (query.isBlank()) {
            loadNews()
            return
        }

        viewModelScope.launch {
            _uiState.value = NewsUiState(isLoading = true)

            try {
                val articles = repository.searchNews(query)

                _uiState.value = NewsUiState(
                    articles = articles
                )
            } catch (e: Exception) {
                _uiState.value = NewsUiState(
                    error = e.message ?: "Неизвестная ошибка"
                )
            }
        }
    }
}