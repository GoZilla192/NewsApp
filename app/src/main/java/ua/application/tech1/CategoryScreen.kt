package ua.application.tech1

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ua.application.tech1.ui.viewmodel.NewsViewModel

data class NewsCategory(
    val name: String,
    val value: String
)

private val categories = listOf(
    NewsCategory("Всі категорії", "general"),
    NewsCategory("Бізнес", "business"),
    NewsCategory("Розваги", "entertainment"),
    NewsCategory("Здоров'я", "health"),
    NewsCategory("Наука", "science"),
    NewsCategory("Спорт", "sports"),
    NewsCategory("Технології", "technology")
)

@Composable
fun CategoryScreen(
    navController: NavController,
    newsViewModel: NewsViewModel
) {
    val selectedCategory by newsViewModel.selectedCategory.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Категорії",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(20.dp).padding(top=30.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(categories) { category ->

                val isSelected = selectedCategory == category.value

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 5.dp)
                        .clickable {
                            newsViewModel.selectCategory(category.value)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                ) {
                    Text(
                        text = category.name,
                        modifier = Modifier.padding(20.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        Button(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 50.dp, horizontal = 16.dp)
        ) {
            Text("На головну")
        }
    }
}