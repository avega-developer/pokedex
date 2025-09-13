package com.example.pokedex.ui.main

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.ui.detail.DetailScreen
import com.example.pokedex.ui.list.ListScreen
import com.example.pokedex.ui.list.ListViewModel
import com.example.pokedex.ui.login.LoginScreen

@Composable
fun NavigationWrapper() {

    val viewModel = hiltViewModel<ListViewModel>()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    )
    {
        composable(Routes.Login.route) {
            LoginScreen(navController)
        }
        composable(Routes.List.route) {
            ListScreen(navController, viewModel)
        }
        composable(
            route = "${Routes.Detail.route}/{name}",
            arguments = listOf(
                navArgument("name") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            DetailScreen(
                navController = navController,
                pokemonId = backStackEntry.arguments?.getString("name") ?: "",
                viewModel = viewModel
            )
        }
    }
}