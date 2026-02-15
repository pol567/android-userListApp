package com.example.userListApp.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun UserDetailScreen(
    userId: String,
    vm: UserListViewModel
) {

    val state = vm.uiState

    when (state) {

        is UserListUiState.Success -> {

            val user = state.users.find { it.id == userId }

            if (user == null) {
                Text("User not found")
                return
            }

            Text(
                """
                Name: ${user.firstName} ${user.lastName}
                
                Birthdate: ${user.birthDate}
                
                Email: ${user.email}
                
                Phone: ${user.phone}
                """.trimIndent()
            )
        }

        UserListUiState.Loading -> {
            Text("Loading...")
        }

        is UserListUiState.Error -> {
            Text("Error: ${state.message}")
        }
    }
}
