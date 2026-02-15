package com.example.userListApp.data.repository

import com.example.userListApp.data.mapper.toDomain
import com.example.userListApp.data.network.RandomUserApi
import com.example.userListApp.domain.User

class UserRepository(
    private val api: RandomUserApi = RandomUserApi()
) {
    suspend fun getUsers(page: Int, results: Int): List<User> {
        return api.fetchUsers(page, results).results.map { it.toDomain() }
    }
}