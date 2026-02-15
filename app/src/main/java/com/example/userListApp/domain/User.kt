package com.example.userListApp.domain

data class User(
    val id: String,
    val firstName: String,
    val lastName: String,
    val birthDate: String,
    val email: String,
    val phone: String
)
