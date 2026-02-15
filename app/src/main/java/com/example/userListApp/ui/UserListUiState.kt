package com.example.userListApp.ui

import com.example.userListApp.domain.User

sealed interface UserListUiState {
    data object Loading : UserListUiState
    data class Error(val message: String) : UserListUiState
    data class Success(
        val users: List<User>,
        val isRefreshing: Boolean,
        val isLoadingMore: Boolean,
        val endReached: Boolean
    ) : UserListUiState
}
