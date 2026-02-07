package com.example.moonoclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.moonoclone.ui.theme.MoonoCloneTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoonoCloneTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val items = listOf("Home", "Stats", "Settings")
                val icons = listOf(
                    Icons.Default.Home,
                    Icons.Default.PieChart,
                    Icons.Default.Settings
                )

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        bottomBar = {
                            if (currentDestination?.route in listOf("home", "stats", "settings")) {
                                NavigationBar {
                                    items.forEachIndexed { index, screen ->
                                        val route = screen.lowercase()
                                        NavigationBarItem(
                                            icon = { Icon(icons[index], contentDescription = screen) },
                                            label = { Text(screen) },
                                            selected = currentDestination?.route == route,
                                            onClick = {
                                                navController.navigate(route) {
                                                    popUpTo(navController.graph.startDestinationId) {
                                                        saveState = true
                                                    }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController, 
                            startDestination = "home",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable("home") {
                                HomeScreen(
                                    onAddTransactionClick = { navController.navigate("add_transaction") }
                                )
                            }
                            composable("stats") {
                                com.example.moonoclone.ui.stats.StatsScreen()
                            }
                            composable("settings") {
                                com.example.moonoclone.ui.settings.SettingsScreen(
                                    onManageCategoriesClick = { navController.navigate("category_list") }
                                )
                            }
                            composable("add_transaction") {
                                com.example.moonoclone.ui.add.AddTransactionScreen(
                                    onBackClick = { navController.popBackStack() },
                                    onSaveClick = { navController.popBackStack() }
                                )
                            }
                            composable("category_list") {
                                com.example.moonoclone.ui.category.CategoryListScreen(
                                    onBackClick = { navController.popBackStack() },
                                    onAddCategoryClick = { navController.navigate("add_edit_category") }
                                )
                            }
                            composable("add_edit_category") {
                                com.example.moonoclone.ui.category.AddEditCategoryScreen(
                                    onBackClick = { navController.popBackStack() },
                                    onSaveClick = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
