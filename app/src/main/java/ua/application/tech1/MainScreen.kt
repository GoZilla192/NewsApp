package ua.application.tech1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ua.application.tech1.ui.screens.NewsScreen
import ua.application.tech1.ui.viewmodel.NewsViewModel

@Composable
fun MainScreen(
    navController: NavController,
    newsViewModel: NewsViewModel
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        NewsScreen(
            modifier = Modifier.weight(1f),
            newsViewModel = newsViewModel
        )

        Button(
            onClick = {
                navController.navigate("category")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp).padding(bottom = 50.dp)
        ) {
            Text("Категорії")
        }
    }
}