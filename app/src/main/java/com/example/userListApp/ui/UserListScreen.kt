package com.example.userListApp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun UserListScreen(
    onUserClick: (String) -> Unit,
    vm: UserListViewModel = viewModel()
) {
    val state = vm.uiState

    when (state) {

        UserListUiState.Loading -> {
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is UserListUiState.Error -> {
            Text(text = state.message)
        }

        is UserListUiState.Success -> {

            val refreshState = rememberPullRefreshState(
                refreshing = state.isRefreshing,
                onRefresh = { vm.refresh() }
            )

            val listState = rememberLazyListState()


            LaunchedEffect(listState) {
                snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                    .collect { lastVisibleIndex ->
                        val total = state.users.size
                        if (lastVisibleIndex != null && lastVisibleIndex >= total - 5) {
                            vm.loadMore()
                        }
                    }
            }

            Box(
                Modifier.pullRefresh(refreshState)
            ) {

                LazyColumn(state = listState) {
                    items(
                        count = state.users.size,
                        key = { index -> state.users[index].id }
                    ) { index ->

                        val u = state.users[index]

                        ListItem(
                            modifier = Modifier.clickable { onUserClick(u.id) },
                            headlineContent = { Text("${u.firstName} ${u.lastName}") },
                            supportingContent = {
                                Text(
                                    "Birth: ${u.birthDate}\nEmail: ${u.email}\nPhone: ${u.phone}"
                                )
                            }
                        )

                        HorizontalDivider()
                    }
                }

                PullRefreshIndicator(
                    refreshing = state.isRefreshing,
                    state = refreshState,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }
        }

    }
}
