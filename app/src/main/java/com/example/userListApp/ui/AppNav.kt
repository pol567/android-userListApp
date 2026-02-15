package com.example.userListApp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNav(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list",
        modifier = modifier
    ) {
        composable("list") {

            val vm: UserListViewModel = androidx.lifecycle.viewmodel.compose.viewModel()

            UserListScreen(
                vm = vm,
                onUserClick = { userId ->
                    navController.navigate("detail/$userId")
                }
            )
        }


        composable(
            route = "detail/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.StringType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            val vm: UserListViewModel = androidx.lifecycle.viewmodel.compose.viewModel()

            UserDetailScreen(
                userId = userId,
                vm = vm
            )

        }
    }
}
