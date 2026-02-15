package com.example.userListApp.data.network

import com.example.userListApp.data.model.UserResponseDto
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class RandomUserApi (
    private val client: io.ktor.client.HttpClient = KtoClientProvider.client
    ){
        suspend fun fetchUsers(page: Int, results: Int): UserResponseDto {
            return client.get("https://randomuser.me/api/") {
                parameter("page", page)
                parameter("results", results)
                parameter("seed", "android_exam_seed")
            }.body()
        }

}