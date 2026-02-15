package com.example.userListApp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserResponseDto(
    val results: List<UserDto>
)

@Serializable
data class UserDto(
    val login: LoginDto,
    val name: NameDto,
    val email: String,
    val phone: String,
    val dob: DobDto
)

@Serializable
data class LoginDto(
    val uuid: String
)


@Serializable
data class NameDto(
    val first: String,
    val last: String
)

@Serializable
data class DobDto(
    val date: String
)


