package ua.application.tech1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel

import ua.application.tech1.ui.viewmodel.NewsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            val newsViewModel: NewsViewModel = viewModel()

            NavHost(
                navController = navController,
                startDestination = "main"
            ) {
                composable("main") {
                    MainScreen(
                        navController = navController,
                        newsViewModel = newsViewModel
                    )
                }

                composable("category") {
                    CategoryScreen(
                        navController = navController,
                        newsViewModel = newsViewModel
                    )
                }
            }
        }
    }
}