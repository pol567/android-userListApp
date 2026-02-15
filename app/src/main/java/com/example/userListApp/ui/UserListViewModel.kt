package com.example.userListApp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userListApp.data.repository.UserRepository
import kotlinx.coroutines.launch

class UserListViewModel(
    private val repo: UserRepository = UserRepository()
) : ViewModel() {

    private var currentPage = 1
    private val pageSize = 20

    var uiState: UserListUiState by mutableStateOf(UserListUiState.Loading)
        private set

    init {
        loadFirstPage()
    }

    fun refresh() {
        loadFirstPage(isRefresh = true)
    }

    fun loadMore() {
        val state = uiState
        if (state !is UserListUiState.Success) return
        if (state.isLoadingMore || state.endReached) return

        uiState = state.copy(isLoadingMore = true)

        viewModelScope.launch {
            try {
                val nextPage = currentPage + 1
                val newUsers = repo.getUsers(nextPage, pageSize)
                currentPage = nextPage

                val merged = state.users + newUsers
                uiState = state.copy(
                    users = merged,
                    isLoadingMore = false,
                    endReached = newUsers.isEmpty()
                )
            } catch (e: Exception) {
                uiState = UserListUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    private fun loadFirstPage(isRefresh: Boolean = false) {
        val prev = uiState
        if (prev is UserListUiState.Success) {
            uiState = prev.copy(isRefreshing = isRefresh, endReached = false)
        } else {
            uiState = UserListUiState.Loading
        }

        viewModelScope.launch {
            try {
                currentPage = 1
                val users = repo.getUsers(currentPage, pageSize)
                uiState = UserListUiState.Success(
                    users = users,
                    isRefreshing = false,
                    isLoadingMore = false,
                    endReached = users.isEmpty()
                )
            } catch (e: Exception) {
                uiState = UserListUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
